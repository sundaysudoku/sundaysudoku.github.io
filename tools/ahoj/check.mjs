// Checks the Ahoj! web app: course content, rules, audio coverage and the offline cache version.
// node tools/ahoj/check.mjs            run the checks
// node tools/ahoj/check.mjs --stamp    write the current file hash into sw.js first
import assert from 'node:assert/strict';
import { createHash } from 'node:crypto';
import { existsSync, readFileSync, writeFileSync } from 'node:fs';
import test from 'node:test';
import {
  Course, NEW_PROGRESS, buildLesson, check, finish, normalize, pointsOf, score, spoken, streakOn, stripDiacritics,
  today, tokens, xpOn,
} from '../../ahoj/logic.js';

const APP = new URL('../../ahoj/', import.meta.url);
const file = (name) => readFileSync(new URL(name, APP));
const course = new Course(JSON.parse(file('content.json')));
const audio = JSON.parse(file('audio/index.json'));
const tasks = [...course.units.flatMap((u) => u.lessons).flatMap((l) => l.tasks ?? []), ...course.exam.map((e) => e.task)];

// ---- Offline cache ----

const sw = file('sw.js').toString();
const files = new Function('self', `${sw.replace(/self\.addEventListener[\s\S]*/, '')}; return FILES;`)({});
const hash = createHash('sha256');
for (const name of files) hash.update(file(name === './' ? 'index.html' : name));
const version = hash.digest('hex').slice(0, 12);
if (process.argv.includes('--stamp')) {
  writeFileSync(new URL('sw.js', APP), sw.replace(/const VERSION = '.*'/, `const VERSION = '${version}'`));
}

test('sw.js carries the hash of the current files', () => {
  assert.ok(file('sw.js').includes(`'${version}'`), 'run: node tools/ahoj/check.mjs --stamp');
});

test('everything the app loads is cached for offline use', () => {
  const packs = new Set(Object.values(audio).map(([pack]) => `audio/${pack}.bin`));
  for (const name of packs) assert.ok(files.includes(name), name);
  for (const [, name] of file('app.js').toString().matchAll(/from '\.\/(.+?)'/g)) assert.ok(files.includes(name), name);
});

// ---- Content ----

test('twelve units with all skills, unique ids and unique items', () => {
  assert.equal(course.units.length, 12);
  for (const unit of course.units) {
    const skills = unit.path.map((l) => l.skill).filter((s) => s !== 'vocab');
    assert.deepEqual(skills, ['grammar', 'reading', 'listening', 'writing', 'speaking', 'test']);
    assert.ok(course.unitTest(unit).length >= 18);
  }
  const ids = course.units.flatMap((u) => u.path).map((l) => l.id);
  assert.equal(new Set(ids).size, ids.length);
  for (const side of ['sk', 'vi']) assert.equal(new Set(course.allItems.map((i) => i[side])).size, course.allItems.length);
});

test('vocabulary lessons build solvable exercises', () => {
  for (const unit of course.units) for (const lesson of unit.lessons.filter((l) => l.items)) {
    for (const ex of buildLesson(lesson.items, unit.items)) {
      if (ex.t === 'choice') {
        assert.ok(ex.options.length >= 3 && ex.options.includes(ex.answer));
        assert.equal(new Set(ex.options).size, ex.options.length);
      } else if (ex.t === 'build') {
        for (const w of tokens(ex.sk)) assert.ok(ex.tokens.includes(w));
        assert.ok(check(ex, tokens(ex.sk).join(' ')).correct);
      } else if (ex.t === 'type') assert.ok(check(ex, ex.sk).correct);
      else assert.ok(ex.t === 'match' && ex.pairs.length >= 4);
    }
  }
});

test('authored tasks are solvable', () => {
  for (const ex of tasks) {
    if (ex.t === 'quiz') {
      assert.ok(ex.options.includes(ex.answer) && ex.options.length >= 2, ex.prompt);
      assert.equal(new Set(ex.options).size, ex.options.length);
    } else if (ex.t === 'gap') {
      assert.ok(ex.prompt.includes('___') && ex.accepted.every((a) => check(ex, a).correct), ex.prompt);
    } else if (ex.t === 'speak') assert.ok(spoken(ex.sk, [stripDiacritics(ex.sk)]));
    else if (ex.t === 'open') assert.ok(ex.model && ex.checklist.length);
    else assert.ok(ex.t === 'build' || ex.body);
  }
});

test('mock exam weights follow the model test', () => {
  const all = course.exam.map((e) => e.task);
  const result = score(all, all.map(() => 1), course.exam.map((e) => e.section));
  assert.equal(result.percent, 100);
  assert.deepEqual(result.sections.map((s) => s.total), [25, 25, 20, 30]);
});

test('every spoken text has a recording inside its pack', () => {
  const texts = [
    ...course.allItems.map((i) => i.sk),
    ...tasks.map((t) => t.audio ?? (t.t === 'open' ? t.model : t.sk)).filter(Boolean),
  ];
  for (const text of texts) {
    assert.ok(audio[text], text);
    const [pack, offset, length] = audio[text];
    const bytes = file(`audio/${pack}.bin`).subarray(offset, offset + length);
    assert.equal(bytes.length, length);
    assert.equal(bytes[0], 0xff, `${text}: not an MP3 frame`);
  }
});

// ---- Rules ----

test('typing forgives missing diacritics but says so', () => {
  const ex = { t: 'type', sk: 'ďakujem' };
  assert.deepEqual(check(ex, ' Ďakujem '), { correct: true, fraction: 1 });
  assert.match(check(ex, 'dakujem').note, /ďakujem/);
  assert.equal(check(ex, 'prosím').correct, false);
  assert.equal(normalize('Dobrý  deň!'), 'dobrý deň');
});

test('self-rated tasks earn partial credit', () => {
  const ex = { t: 'open', points: 10 };
  assert.deepEqual(check(ex, '0.7'), { correct: true, fraction: 0.7 });
  assert.equal(check(ex, '0.3').correct, false);
  assert.equal(pointsOf(ex), 10);
});

test('progress tracks streak, unlocks and mistakes', () => {
  let p = NEW_PROGRESS;
  assert.ok(course.isUnlocked(p, 'u1l1') && course.isUnlocked(p, 'u5l1') && !course.isUnlocked(p, 'u1l2'));
  p = finish(p, { lessonId: 'u1l1', xp: 10, wrong: ['variť'], right: ['variť', 'vstávať'], day: 100 });
  assert.ok(course.isUnlocked(p, 'u1l2'));
  assert.deepEqual(p.mistakes, { variť: 1 });
  assert.equal(course.reviewItems(p)[0].sk, 'variť');
  p = finish(p, { lessonId: null, xp: 5, wrong: [], right: ['variť'], day: 101 });
  assert.deepEqual([streakOn(p, 101), xpOn(p, 101), p.xp, p.mistakes], [2, 5, 15, {}]);
  assert.deepEqual([streakOn(p, 102), streakOn(p, 103)], [2, 0]);
  assert.equal(finish(p, { lessonId: null, xp: 5, wrong: [], right: [], day: 105 }).streak, 1);
  assert.equal(today(new Date(2026, 0, 2, 0, 5)) - today(new Date(2026, 0, 1, 23, 55)), 1);
});

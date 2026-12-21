// Course rules without any screen code: exercises, answer checking, progress.
// Port of Exercises.kt, Content.kt and Progress.kt of the Android app.

export const DAILY_GOAL_XP = 30;
export const PASS_PERCENT = 70;

export const SKILL_ICONS = {
  vocab: '📖', grammar: '🧩', reading: '👓', listening: '🎧', writing: '✍️', speaking: '🗣️', test: '🏁',
};

export function shuffled(list, random = Math.random) {
  const copy = [...list];
  for (let i = copy.length - 1; i > 0; i--) {
    const j = Math.floor(random() * (i + 1));
    [copy[i], copy[j]] = [copy[j], copy[i]];
  }
  return copy;
}

const distinctBy = (list, key) => {
  const seen = new Set();
  return list.filter((x) => !seen.has(key(x)) && seen.add(key(x)));
};

// ---- Answers ----

export const normalize = (text) =>
  text.normalize('NFC').toLowerCase().replace(/[.,!?]/g, ' ').trim().replace(/\s+/g, ' ');

export const stripDiacritics = (text) => text.normalize('NFD').replace(/\p{Mn}+/gu, '');

export const tokens = (sentence) => normalize(sentence).split(' ');

function typed(answer, accepted) {
  const given = normalize(answer);
  if (accepted.some((a) => normalize(a) === given)) return { correct: true };
  const close = accepted.find((a) => stripDiacritics(normalize(a)) === stripDiacritics(given));
  return close ? { correct: true, note: `Đúng rồi, nhưng chú ý dấu: ${close}` } : { correct: false };
}

/** The verdict on an answer: {correct, note?, fraction}. */
export function check(exercise, answer) {
  const verdict = (() => {
    switch (exercise.t) {
      case 'choice':
      case 'quiz': return { correct: answer === exercise.answer };
      case 'build': return { correct: normalize(answer) === normalize(exercise.sk) };
      case 'type': return typed(answer, [exercise.sk]);
      case 'gap': return typed(answer, exercise.accepted);
      case 'speak': return { correct: answer === 'ok' };
      case 'open': return { correct: Number(answer) >= 0.6, fraction: Number(answer) };
      default: return { correct: true };
    }
  })();
  return { fraction: verdict.correct ? 1 : 0, ...verdict };
}

/** True when speech recognition heard something close enough to the expected sentence. */
export function spoken(expected, heard) {
  const wanted = tokens(stripDiacritics(expected));
  return heard.some((attempt) => {
    const got = new Set(tokens(stripDiacritics(attempt)));
    return wanted.filter((w) => got.has(w)).length >= wanted.length * 0.7;
  });
}

export function correctAnswer(exercise) {
  switch (exercise.t) {
    case 'choice':
    case 'quiz': return exercise.answer;
    case 'gap': return exercise.accepted[0];
    default: return exercise.sk ?? '';
  }
}

export const pointsOf = (exercise) => (exercise.t === 'info' ? 0 : exercise.points ?? 1);

/** Slovak text used to track mistakes for review. */
export const keyOf = (exercise) => (['choice', 'build', 'type'].includes(exercise.t) ? exercise.sk : null);

/** Slovak text read aloud after the answer is checked. */
export const sayOf = (exercise) => (['choice', 'build', 'type', 'speak'].includes(exercise.t) ? exercise.sk : null);

// ---- Vocabulary lessons ----

function choice(item, kind, items, pool, random) {
  const usable = (o) => !!o.sentence === !!item.sentence && o.sk !== item.sk && o.vi !== item.vi;
  const wrong = distinctBy(
    [...shuffled(items.filter(usable), random), ...shuffled(pool.filter(usable), random)], (o) => o.sk,
  ).slice(0, 3);
  const text = (o) => (kind === 'sk-vi' ? o.vi : o.sk);
  const options = shuffled([...new Set([...wrong, item].map(text))], random);
  return { t: 'choice', kind, sk: item.sk, vi: item.vi, options, answer: text(item) };
}

function sentence(item, items, random) {
  const answer = tokens(item.sk);
  const others = items.filter((o) => o.sentence && o.sk !== item.sk).flatMap((o) => tokens(o.sk));
  const extra = shuffled([...new Set(others)].filter((w) => !answer.includes(w)), random).slice(0, 3);
  return { t: 'build', sk: item.sk, vi: item.vi, tokens: shuffled([...answer, ...extra], random) };
}

/** Exercise queue for vocabulary items. The pool supplies wrong options. */
export function buildLesson(items, pool, random = Math.random) {
  const first = shuffled(items, random).map((item) => choice(item, 'sk-vi', items, pool, random));
  const words = items.filter((item) => !item.sentence);
  const match = words.length >= 4 ? [{ t: 'match', pairs: shuffled(words, random).slice(0, 5) }] : [];
  const second = shuffled(items, random).map((item, index) => {
    if (item.sentence) {
      return index % 3 === 2 ? choice(item, 'listen', items, pool, random) : sentence(item, items, random);
    }
    if (index % 3 === 2) return { t: 'type', sk: item.sk, vi: item.vi };
    return choice(item, index % 3 === 0 ? 'vi-sk' : 'listen', items, pool, random);
  });
  return [...first, ...match, ...second];
}

// ---- Course ----

export class Course {
  constructor(content) {
    this.units = content.units.map((unit) => ({
      ...unit,
      items: unit.lessons.flatMap((l) => l.items ?? []),
      path: [...unit.lessons, { id: `${unit.id}test`, title: 'Kiểm tra cuối chặng', skill: 'test' }],
    }));
    this.exam = content.exam;
    this.allItems = this.units.flatMap((u) => u.items);
  }

  unitOf(lessonId) {
    return this.units.find((u) => u.path.some((l) => l.id === lessonId));
  }

  lesson(id) {
    return this.unitOf(id).path.find((l) => l.id === id);
  }

  /** Vocabulary plus a sample of each skill's closed tasks. */
  unitTest(unit, random = Math.random) {
    const words = shuffled(unit.items, random).slice(0, 6);
    const vocab = words.map((w) => choice(w, 'sk-vi', words, unit.items, random));
    const skills = unit.lessons.filter((l) => l.tasks).flatMap((l) =>
      shuffled(l.tasks.filter((t) => ['quiz', 'gap', 'build'].includes(t.t)), random).slice(0, 3));
    return [...vocab, ...skills];
  }

  /** The first lesson of every unit is open, so a learner can start at any topic. */
  isUnlocked(progress, lessonId) {
    const { path } = this.unitOf(lessonId);
    const index = path.findIndex((l) => l.id === lessonId);
    return index === 0 || progress.completed.includes(path[index - 1].id);
  }

  /** Items for a review session: the ones missed most often first. */
  reviewItems(progress, count = 8) {
    const learned = this.units.flatMap((u) => u.lessons)
      .filter((l) => l.items && progress.completed.includes(l.id)).flatMap((l) => l.items);
    return shuffled(learned)
      .sort((a, b) => (progress.mistakes[b.sk] ?? 0) - (progress.mistakes[a.sk] ?? 0)).slice(0, count);
  }

  /** What to run: {title, exercises, hearts?, scored?, sections?}. */
  plan(run, progress) {
    if (run.kind === 'review') {
      return { title: 'Ôn tập', exercises: buildLesson(this.reviewItems(progress), this.allItems) };
    }
    if (run.kind === 'exam') {
      return {
        title: 'Đề thi thử A2', scored: true,
        exercises: this.exam.map((e) => e.task), sections: this.exam.map((e) => e.section),
      };
    }
    const lesson = this.lesson(run.lessonId);
    const unit = this.unitOf(run.lessonId);
    if (lesson.skill === 'test') {
      return { title: `${lesson.title}: ${unit.title}`, exercises: this.unitTest(unit), scored: true };
    }
    if (lesson.items) {
      return { title: lesson.title, exercises: buildLesson(lesson.items, unit.items), hearts: 5 };
    }
    return { title: lesson.title, exercises: lesson.tasks };
  }
}

// ---- Progress ----

export const NEW_PROGRESS = {
  xp: 0, streak: 0, lastDay: -1, xpOnLastDay: 0, completed: [], mistakes: {}, examBest: 0,
};

/** Days since 1970 in local time. */
export const today = (now = new Date()) =>
  Math.floor((now.getTime() - now.getTimezoneOffset() * 60000) / 86400000);

export const streakOn = (p, day) => (p.lastDay >= day - 1 ? p.streak : 0);
export const xpOn = (p, day) => (p.lastDay === day ? p.xpOnLastDay : 0);

/** Records a finished session. lessonId is null when nothing is completed. */
export function finish(p, { lessonId, xp, wrong, right, day }) {
  const mistakes = { ...p.mistakes };
  for (const k of wrong) mistakes[k] = (mistakes[k] ?? 0) + 1;
  for (const k of new Set(right)) {
    if (wrong.includes(k)) continue;
    if (mistakes[k] > 1) mistakes[k]--;
    else delete mistakes[k];
  }
  return {
    ...p,
    xp: p.xp + xp,
    streak: p.lastDay === day ? p.streak : p.lastDay === day - 1 ? p.streak + 1 : 1,
    lastDay: day,
    xpOnLastDay: xpOn(p, day) + xp,
    completed: lessonId ? [...new Set([...p.completed, lessonId])] : p.completed,
    mistakes,
  };
}

/** Percent and per-section points from first-attempt fractions, indexed like the exercises. */
export function score(exercises, fractions, sections) {
  const earned = exercises.map((e, i) => (fractions[i] ?? 0) * pointsOf(e));
  const sum = (list) => list.reduce((a, b) => a + b, 0);
  const total = Math.max(1, sum(exercises.map(pointsOf)));
  return {
    percent: Math.round((sum(earned) / total) * 100),
    sections: [...new Set(sections ?? [])].map((name) => ({
      name,
      earned: sum(earned.filter((_, i) => sections[i] === name)),
      total: sum(exercises.filter((_, i) => sections[i] === name).map(pointsOf)),
    })),
  };
}

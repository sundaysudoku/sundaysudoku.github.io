import {
  Course, DAILY_GOAL_XP, NEW_PROGRESS, PASS_PERCENT, SKILL_ICONS, check, correctAnswer, finish, keyOf, sayOf, score,
  shuffled, spoken, streakOn, today, tokens, xpOn,
} from './logic.js';
import { loadAudioIndex, speak, stop } from './audio.js';

const SLOVAK_LETTERS = 'áäčďéíĺľňóôŕšťúýž';
const STORE_KEY = 'ahoj.progress';
const root = document.getElementById('app');

/** Creates an element. Properties starting with "on" are listeners, "class" and "aria-" are attributes. */
function h(tag, props = {}, ...children) {
  const el = document.createElement(tag);
  for (const [name, value] of Object.entries(props)) {
    if (name.startsWith('on')) el.addEventListener(name.slice(2), value);
    else if (name === 'class' || name === 'style' || name.startsWith('aria-')) el.setAttribute(name, value);
    else el[name] = value;
  }
  el.append(...children.flat().filter((c) => c !== null && c !== undefined && c !== false));
  return el;
}

const button = (cls, text, onclick, props = {}) => h('button', { type: 'button', class: cls, onclick, ...props }, text);
const card = (text, cls = '') => h('div', { class: `card ${cls}` }, text);
const bar = (share) => h('div', { class: 'bar' }, h('i', { style: `width:${Math.min(1, share) * 100}%` }));
const speaker = (text, size) =>
  button('speaker', '🔊', () => speak(text), { 'aria-label': 'Nghe', style: `--size:${size}px` });

// ---- Saved progress ----

function loadProgress() {
  try {
    return { ...NEW_PROGRESS, ...JSON.parse(localStorage.getItem(STORE_KEY)) };
  } catch {
    return NEW_PROGRESS;
  }
}

function saveProgress(value) {
  progress = value;
  try {
    localStorage.setItem(STORE_KEY, JSON.stringify(value));
  } catch { /* private mode or full storage: keep going in memory */ }
}

let progress = loadProgress();
let course;
let mapScroll = 0;

// ---- Map ----

const installed = navigator.standalone === true || matchMedia('(display-mode: standalone)').matches;
const isIos = /iPhone|iPad|iPod/.test(navigator.userAgent)
  || (navigator.platform === 'MacIntel' && navigator.maxTouchPoints > 1);

function installCard() {
  if (installed || !isIos) return null;
  return h('div', { class: 'panel install' },
    h('h2', {}, '📲 Cài Ahoj! lên máy trước khi học'),
    h('p', {}, 'Tiến độ học trong Safari không tự chuyển sang app đã cài, nên hãy cài trước.'),
    h('ol', {},
      h('li', {}, 'Bấm nút Chia sẻ của Safari (hình vuông có mũi tên lên). Nếu không thấy, bấm nút ••• rồi chọn Chia sẻ.'),
      h('li', {}, 'Chọn “Thêm vào MH chính”.'),
      h('li', {}, 'Để bật “Mở dưới dạng ứng dụng web” nếu có, rồi bấm Thêm.')));
}

function showHome() {
  stop();
  const day = today();
  const xpToday = xpOn(progress, day);
  const list = h('main', { class: 'scroll', onscroll: () => { mapScroll = list.scrollTop; } },
    installCard(),
    h('div', { class: 'panel' },
      h('div', { class: 'goal' },
        h('span', {}, 'Mục tiêu hôm nay'),
        h('span', {}, `${Math.min(xpToday, DAILY_GOAL_XP)}/${DAILY_GOAL_XP} XP`)),
      bar(xpToday / DAILY_GOAL_XP)),
    h('div', { class: 'panel' },
      h('h2', {}, '🎓 Đề thi thử A2'),
      h('p', {}, `Đọc và ngữ pháp, nghe, viết, nói theo cấu trúc đề mẫu. Cần ${PASS_PERCENT}% để đạt.`
        + (progress.examBest > 0 ? ` Điểm cao nhất của bạn: ${progress.examBest}%.` : '')),
      button('big', 'Làm đề thi thử', () => startRun({ kind: 'exam' }))),
    course.units.map((unit, i) => h('section', {},
      h('div', { class: 'unit' },
        h('small', {}, `CHẶNG ${i + 1}`),
        h('h2', {}, `${unit.emoji} ${unit.title}`),
        h('p', {}, unit.tip)),
      unit.path.map((lesson) => {
        const done = progress.completed.includes(lesson.id);
        const open = course.isUnlocked(progress, lesson.id);
        return button(`node${done ? ' done' : ''}`,
          [h('i', { 'aria-hidden': 'true' }, done ? '✓' : open ? SKILL_ICONS[lesson.skill] : '🔒'), lesson.title],
          () => startRun({ kind: 'lesson', lessonId: lesson.id }), { disabled: !open });
      }))));

  root.replaceChildren(
    h('header', { class: 'home-top' },
      h('h1', {}, 'Ahoj!'),
      h('span', { class: 'stat', 'aria-label': 'Chuỗi ngày học' }, `🔥 ${streakOn(progress, day)}`),
      h('span', { class: 'stat', 'aria-label': 'Điểm XP' }, `⭐ ${progress.xp}`)),
    list,
    h('div', { class: 'footer' }, button('big amber', 'Ôn tập từ hay sai', () => startRun({ kind: 'review' }),
      { disabled: course.reviewItems(progress, 1).length === 0 })));
  list.scrollTop = mapScroll;
}

// ---- One run through a list of exercises ----

function startRun(run) {
  const keepScroll = mapScroll;
  const plan = course.plan(run, progress);
  const queue = [...plan.exercises];
  const fractions = [];
  const wrong = new Set();
  const right = new Set();
  let hearts = plan.hearts ?? 0;
  let position = 0;

  function leave() {
    mapScroll = keepScroll;
    showHome();
  }

  function next() {
    stop();
    if (plan.hearts && hearts <= 0) {
      showEnd('💔', 'Hết tim rồi', [`Đừng nản, hãy thử lại bài "${plan.title}" nhé.`], leave);
    } else if (position >= queue.length) {
      showEnd('🎉', 'Hoàn thành!', record(), leave);
    } else {
      showExercise();
    }
  }

  function record() {
    const result = score(plan.exercises, fractions, plan.sections);
    const passed = !plan.scored || result.percent >= PASS_PERCENT;
    const xp = run.kind === 'exam' ? (passed ? 50 : 10)
      : run.kind === 'review' ? 5
        : plan.scored ? (passed ? 20 : 5)
          : wrong.size === 0 ? 15 : 10;
    const updated = finish(progress, {
      lessonId: passed ? run.lessonId : null, xp, wrong: [...wrong], right: [...right], day: today(),
    });
    if (run.kind === 'exam') updated.examBest = Math.max(updated.examBest, result.percent);
    saveProgress(updated);
    const points = (n) => String(Math.round(n * 10) / 10).replace('.', ',');
    return [
      ...(plan.scored ? [
        `Điểm: ${result.percent}%`,
        passed ? `Đạt (cần ${PASS_PERCENT}%)` : `Chưa đạt, cần ${PASS_PERCENT}%`,
        ...result.sections.map((s) => `${s.name.replace(/ \(.*/, '')}: ${points(s.earned)}/${s.total}`),
      ] : []),
      `+${xp} XP`,
      `Chuỗi ngày học: ${streakOn(updated, today())} ngày`,
      ...(!plan.scored && wrong.size ? [`Cần ôn thêm ${wrong.size} mục.`] : []),
    ];
  }

  function showExercise() {
    const exercise = queue[position];
    const selfPaced = exercise.t === 'info' || exercise.t === 'open';
    let answer = null;
    let verdict = null;

    const go = button('big', selfPaced ? 'Tiếp tục' : 'Kiểm tra', () => (verdict ? advance() : submit()), { disabled: true });
    const footer = h('div', { class: 'footer' }, go);
    const heartsLabel = plan.hearts && h('span', { class: 'hearts' }, `❤️ ${hearts}`);
    const lockers = [];
    const body = BODIES[exercise.t](exercise, {
      answer(value) {
        if (verdict) return;
        answer = value;
        go.disabled = value === null;
      },
      slip: (key) => wrong.add(key),
      submit: () => { if (!go.disabled) go.click(); },
      onLock: (fn) => lockers.push(fn),
    });

    function advance() {
      position++;
      next();
    }

    function submit() {
      const result = check(exercise, answer);
      if (position < plan.exercises.length) fractions[position] = result.fraction;
      const key = keyOf(exercise);
      if (result.correct) {
        if (key) right.add(key);
      } else {
        if (key) wrong.add(key);
        if (plan.hearts) heartsLabel.textContent = `❤️ ${--hearts}`;
        if (!plan.scored && exercise.t !== 'speak' && exercise.t !== 'open') queue.push(exercise);
      }
      if (selfPaced) {
        advance();
        return;
      }
      verdict = result;
      document.activeElement?.blur();
      lockers.forEach((fn) => fn());
      const detail = result.note ?? (result.correct ? null : `Đáp án đúng: ${correctAnswer(exercise)}`);
      footer.before(h('div', { class: `feedback${result.correct ? ' ok' : ''}`, role: 'status' },
        h('b', {}, result.correct ? 'Chính xác!' : 'Chưa đúng'), detail));
      go.textContent = 'Tiếp tục';
      go.classList.add(result.correct ? 'green' : 'red');
      const say = sayOf(exercise);
      if (say) speak(say);
    }

    root.replaceChildren(
      h('header', { class: 'session-top' },
        button('close', '✕', () => askQuit(leave), { 'aria-label': 'Thoát' }),
        bar(position / queue.length),
        heartsLabel),
      plan.sections ? h('p', { class: 'section' }, plan.sections[position]) : '',
      h('main', { class: 'scroll' }, body),
      footer);
  }

  next();
}

function askQuit(leave) {
  const dialog = h('dialog', { onclose: () => dialog.remove() },
    h('h2', {}, 'Thoát bài học?'),
    h('p', {}, 'Tiến độ của bài này sẽ không được lưu.'),
    h('div', {},
      button('', 'Học tiếp', () => dialog.close()),
      button('', 'Thoát', () => { dialog.close(); leave(); })));
  document.body.append(dialog);
  dialog.showModal();
}

function showEnd(emoji, headline, lines, leave) {
  root.replaceChildren(
    h('main', { class: 'end' }, h('div', { class: 'emoji' }, emoji), h('h1', {}, headline), lines.map((l) => h('p', {}, l))),
    h('div', { class: 'footer' }, button('big', 'Về bản đồ', leave)));
}

// ---- Exercise bodies ----
// Each returns the elements to show and reports through ui: answer(value or null), onLock(fn), slip(key), submit().

const instruction = (text) => h('h1', { class: 'instruction' }, text);
const prompt = (text, say) => h('div', { class: 'prompt' }, say && speaker(say, 48), h('span', {}, text));

/** Buttons of which one is selected. Values are the answers, labels are shown. */
function optionList(ui, options, { cls = 'options', onpick } = {}) {
  const buttons = options.map(([value, label]) => button('option', label, (event) => {
    buttons.forEach((b) => b.setAttribute('aria-pressed', String(b === event.currentTarget)));
    ui.answer(value);
    onpick?.(value);
  }, { 'aria-pressed': 'false' }));
  ui.onLock(() => buttons.forEach((b) => { b.disabled = true; }));
  return h('div', { class: cls }, buttons);
}

/** A text field with the Slovak letters that are missing on most keyboards. */
function slovakInput(ui, { lines = 1, oninput }) {
  const field = h(lines > 1 ? 'textarea' : 'input', {
    class: 'field', placeholder: 'Nhập câu trả lời', autocomplete: 'off', spellcheck: false, lang: 'sk',
    autocapitalize: lines > 1 ? 'sentences' : 'off', enterKeyHint: lines > 1 ? 'enter' : 'done',
    'aria-label': 'Câu trả lời',
    oninput: () => oninput(field.value),
    onkeydown: (e) => { if (lines === 1 && e.key === 'Enter' && !e.isComposing) { e.preventDefault(); ui.submit(); } },
  });
  field.setAttribute('autocorrect', 'off');
  const letters = [...SLOVAK_LETTERS].map((letter) => button('', letter, () => {
    field.setRangeText(letter, field.selectionStart, field.selectionEnd, 'end');
    oninput(field.value);
  }));
  // Keeps the keyboard open and the cursor in place while tapping letters.
  const row = h('div', { class: 'letters', onmousedown: (e) => e.preventDefault() }, letters);
  const lock = () => [field, ...letters].forEach((el) => { el.disabled = true; });
  ui.onLock(lock);
  return { nodes: [field, row], lock };
}

const textAnswer = (ui) => slovakInput(ui, { oninput: (text) => ui.answer(text.trim() ? text : null) }).nodes;

/** Plays the script now and on tap; the text appears once the answer is checked. */
function audioBox(script, ui) {
  const box = h('div', {}, h('div', { class: 'audio' }, speaker(script, 72),
    h('span', { class: 'muted' }, 'Bấm loa để nghe lại. Trong kỳ thi bạn được nghe hai lần.')));
  ui.onLock(() => box.append(card(script, 'blue')));
  speak(script);
  return box;
}

const BODIES = {
  choice(ex, ui) {
    if (ex.kind !== 'vi-sk') speak(ex.sk);
    const head = {
      'sk-vi': () => [instruction('Chọn nghĩa đúng'), prompt(ex.sk, ex.sk)],
      'vi-sk': () => [instruction('Tiếng Slovak nói thế nào?'), prompt(ex.vi)],
      listen: () => [instruction('Nghe và chọn đúng'), h('div', { class: 'center' }, speaker(ex.sk, 96))],
    }[ex.kind]();
    return [...head, optionList(ui, ex.options.map((o) => [o, o]), { onpick: ex.kind === 'vi-sk' ? speak : undefined })];
  },

  match(ex, ui) {
    let matched = 0;
    const picked = {};
    const column = (side) => shuffled(ex.pairs).map((pair) => {
      const b = button('option', pair[side], () => {
        picked[side]?.b.setAttribute('aria-pressed', 'false');
        picked[side] = { pair, b };
        b.setAttribute('aria-pressed', 'true');
        if (side === 'sk') speak(pair.sk);
        resolve();
      }, { 'aria-pressed': 'false' });
      return b;
    });
    function resolve() {
      const { sk, vi } = picked;
      if (!sk || !vi) return;
      const ok = sk.pair === vi.pair;
      if (!ok) ui.slip(sk.pair.sk);
      for (const { b } of [sk, vi]) {
        b.setAttribute('aria-pressed', 'false');
        b.disabled = ok;
        b.classList.toggle('matched', ok);
      }
      delete picked.sk;
      delete picked.vi;
      if (ok && ++matched === ex.pairs.length) ui.answer('done');
    }
    const left = column('sk');
    const rightSide = column('vi');
    return [instruction('Ghép từ với nghĩa'), h('div', { class: 'columns' }, left.flatMap((b, i) => [b, rightSide[i]]))];
  },

  build(ex, ui) {
    const words = ex.tokens ?? shuffled(tokens(ex.sk));
    const line = h('div', { class: 'tokens answer', 'aria-label': 'Câu của bạn' });
    const publish = () => ui.answer(line.children.length ? [...line.children].map((c) => c.textContent).join(' ') : null);
    const bank = words.map((word) => {
      const b = button('token', word, () => {
        b.disabled = true;
        b.classList.add('used');
        const chosen = button('token', word, () => {
          chosen.remove();
          b.disabled = false;
          b.classList.remove('used');
          publish();
        });
        line.append(chosen);
        publish();
      });
      return b;
    });
    ui.onLock(() => [...bank, ...line.children].forEach((b) => { b.disabled = true; }));
    return [instruction('Dịch sang tiếng Slovak'), prompt(ex.vi), line, h('div', { class: 'tokens' }, bank)];
  },

  type: (ex, ui) => [instruction('Gõ bằng tiếng Slovak'), prompt(ex.vi), ...textAnswer(ui)],

  info(ex, ui) {
    queueMicrotask(() => ui.answer('ok'));
    return [instruction(ex.title), card(ex.body)];
  },

  quiz: (ex, ui) => [
    instruction(ex.instruction),
    ex.passage && card(ex.passage),
    ex.audio && audioBox(ex.audio, ui),
    ex.prompt && h('p', { class: 'question' }, ex.prompt),
    optionList(ui, shuffled(ex.options).map((o) => [o, o])),
  ],

  gap: (ex, ui) => [
    instruction(ex.instruction),
    ex.audio && audioBox(ex.audio, ui),
    h('p', { class: 'question' }, ex.prompt),
    ...textAnswer(ui),
  ],

  speak(ex, ui) {
    const result = h('div', { class: 'stack' });
    const rate = optionList(ui, [['ok', 'Tôi nói được'], ['no', 'Chưa nói được']], { cls: 'columns' });
    // iOS offers speech recognition in Safari only, not in apps on the Home Screen.
    const Recognition = isIos && installed ? undefined : globalThis.SpeechRecognition ?? globalThis.webkitSpeechRecognition;
    if (Recognition) result.append(recognizer(Recognition, ex, ui, result));
    return [
      instruction('Nói to câu sau'), prompt(ex.sk, ex.sk), h('p', { class: 'muted' }, ex.vi),
      h('div', { class: 'stack', style: 'margin-top:24px' },
        result,
        h('p', { class: 'muted' }, Recognition ? 'Hoặc tự đánh giá:' : 'Nghe mẫu, nói to theo, rồi tự đánh giá:'),
        rate),
    ];
  },

  open(ex, ui) {
    const writing = ex.kind === 'write';
    const nodes = [instruction(writing ? 'Viết' : 'Nói'), card(ex.prompt)];
    let input;
    if (writing) {
      const target = ex.words ? ` (yêu cầu ${ex.words[0]}–${ex.words[1]} từ)` : '';
      const count = h('p', { class: 'muted' }, `Số từ: 0${target}`);
      input = slovakInput(ui, {
        lines: 5,
        oninput: (text) => { count.textContent = `Số từ: ${text.split(/\s+/).filter(Boolean).length}${target}`; },
      });
      nodes.push(...input.nodes, count);
    } else {
      nodes.push(h('p', { class: 'muted' },
        'Hãy nói to câu trả lời của bạn bằng tiếng Slovak, như đang ở phòng thi. Sau đó xem bài mẫu.'));
    }
    const reveal = button('big amber', 'Xem bài mẫu và tự chấm', () => {
      input?.lock();
      const model = h('div', {},
        h('p', { class: 'sub' }, 'Bài mẫu', speaker(ex.model, 44)),
        card(ex.model, 'green'),
        h('p', { class: 'sub' }, 'Bài của bạn cần có:'),
        h('ul', { class: 'checklist' }, ex.checklist.map((c) => h('li', {}, c))),
        h('p', { class: 'sub', style: 'margin-bottom:8px' }, 'Tự chấm bài của bạn:'),
        optionList(ui, [['1', 'Đạt đủ các ý, ít lỗi'], ['0.7', 'Đạt phần lớn, còn lỗi'], ['0.3', 'Thiếu nhiều ý hoặc chưa làm được']]));
      reveal.replaceWith(model);
      model.scrollIntoView({ block: 'start', behavior: 'smooth' });
    }, { style: 'margin-top:16px' });
    nodes.push(reveal);
    return nodes;
  },
};

function recognizer(Recognition, ex, ui, result) {
  let active = null;
  const heard = h('p', { class: 'muted' });
  const mic = button('big amber', '🎤 Bấm để nói', () => {
    if (active) {
      active.stop();
      return;
    }
    stop();
    active = new Recognition();
    Object.assign(active, { lang: 'sk-SK', maxAlternatives: 5, interimResults: false });
    active.onresult = (e) => {
      const attempts = [...e.results[0]].map((a) => a.transcript);
      const ok = spoken(ex.sk, attempts);
      heard.textContent = `Máy nghe được: ${attempts[0]}. ${ok ? 'Khớp câu mẫu.' : 'Chưa khớp, hãy nói lại.'}`;
      heard.className = 'card blue';
      ui.answer(ok ? 'ok' : 'no');
    };
    active.onerror = (e) => {
      if (e.error === 'no-speech' || e.error === 'aborted') return;
      heard.textContent = 'Không dùng được nhận dạng giọng nói. Hãy tự đánh giá bên dưới.';
      mic.remove();
    };
    active.onend = () => {
      active = null;
      mic.textContent = '🎤 Bấm để nói';
    };
    mic.textContent = '🎤 Đang nghe...';
    try {
      active.start();
    } catch {
      active.onerror({ error: 'failed' });
    }
  });
  ui.onLock(() => { mic.disabled = true; active?.abort(); });
  return h('div', { class: 'stack' }, mic, heard);
}

// ---- Start ----

function followKeyboard() {
  const view = globalThis.visualViewport;
  if (!view) return;
  const update = () => {
    if (view.scale > 1.01) return;
    const keyboard = innerHeight - view.height > 120;
    document.documentElement.classList.toggle('keyboard', keyboard);
    root.style.setProperty('--view-height', keyboard ? `${view.height}px` : '100%');
    root.style.setProperty('--view-top', keyboard ? `${view.offsetTop}px` : '0px');
  };
  view.addEventListener('resize', update);
  view.addEventListener('scroll', update);
}

async function start() {
  followKeyboard();
  const [content] = await Promise.all([fetch('content.json').then((r) => r.json()), loadAudioIndex()]);
  course = new Course(content);
  showHome();
}

start().catch(() => {
  root.replaceChildren(h('main', { class: 'end' }, h('h1', {}, 'Chưa tải được bài học'),
    h('p', {}, 'Hãy kiểm tra mạng rồi mở lại app.')));
});
if ('serviceWorker' in navigator) navigator.serviceWorker.register('sw.js').catch(() => {});

// Slovak audio: recorded clips packed per unit, with the phone's own voice as a fallback.

const RATE = 0.85;
// A tiny silent WAV. iOS only lets a page play sound later if the element first played inside a tap.
const SILENCE = 'data:audio/wav;base64,UklGRiQAAABXQVZFZm10IBAAAAABAAEARKwAAIhYAQACABAAZGF0YQAAAAA=';

const player = new Audio();
const packs = new Map();
let index = {};
let request = 0;
let url = null;

export async function loadAudioIndex() {
  try {
    index = await (await fetch('audio/index.json')).json();
  } catch {
    index = {};
  }
}

document.addEventListener('click', () => {
  if (player.src) return;
  player.src = SILENCE;
  player.play().catch(() => {});
}, { once: true, capture: true });

document.addEventListener('visibilitychange', () => document.hidden && stop());

function pack(name) {
  if (!packs.has(name)) {
    const loading = fetch(`audio/${name}.bin`).then((r) => {
      if (!r.ok) throw new Error(`audio/${name}.bin: ${r.status}`);
      return r.arrayBuffer();
    });
    loading.catch(() => packs.delete(name));
    packs.set(name, loading);
  }
  return packs.get(name);
}

export async function speak(text) {
  stop();
  const mine = request;
  try {
    const [name, offset, length] = index[text];
    const data = await pack(name);
    if (mine !== request) return;
    if (url) URL.revokeObjectURL(url);
    url = URL.createObjectURL(new Blob([data.slice(offset, offset + length)], { type: 'audio/mpeg' }));
    player.src = url;
    await player.play();
  } catch (error) {
    // AbortError only means a newer clip replaced this one; NotAllowedError means iOS wants a tap first.
    if (mine === request && !['AbortError', 'NotAllowedError'].includes(error.name)) deviceVoice(text);
  }
}

export function stop() {
  request++;
  player.pause();
  globalThis.speechSynthesis?.cancel();
}

function deviceVoice(text) {
  const synth = globalThis.speechSynthesis;
  const voice = synth?.getVoices().find((v) => v.lang.toLowerCase().startsWith('sk'));
  if (!voice) return;
  const utterance = new SpeechSynthesisUtterance(text);
  Object.assign(utterance, { voice, lang: 'sk-SK', rate: RATE });
  synth.speak(utterance);
}

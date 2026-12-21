// Keeps the whole app on the phone so it works offline.
// VERSION is a hash of the files below; run `node tools/ahoj/check.mjs --stamp` after changing any of them.
const VERSION = '019503ce7a87';
const FILES = [
  './', 'app.css', 'app.js', 'logic.js', 'audio.js', 'content.json', 'manifest.webmanifest',
  'icon.svg', 'icon-180.png', 'icon-192.png', 'icon-512.png', 'audio/index.json',
  ...['u1', 'u2', 'u3', 'u4', 'u5', 'u6', 'u7', 'u8', 'u9', 'u10', 'u11', 'u12', 'exam'].map((p) => `audio/${p}.bin`),
];
const CACHE = `ahoj-${VERSION}`;

self.addEventListener('install', (event) => {
  event.waitUntil(caches.open(CACHE).then((cache) =>
    cache.addAll(FILES.map((file) => new Request(file, { cache: 'reload' })))));
});

// A new version waits until the app is closed, so one run never mixes files of two versions.
self.addEventListener('activate', (event) => {
  event.waitUntil(caches.keys()
    .then((keys) => Promise.all(keys.filter((k) => k.startsWith('ahoj-') && k !== CACHE).map((k) => caches.delete(k))))
    .then(() => self.clients.claim()));
});

self.addEventListener('fetch', (event) => {
  const url = new URL(event.request.url);
  if (event.request.method !== 'GET' || url.origin !== location.origin) return;
  const key = event.request.mode === 'navigate' ? './' : event.request;
  event.respondWith(caches.open(CACHE)
    .then((cache) => cache.match(key, { ignoreSearch: true }))
    .then((hit) => hit ?? fetch(event.request)));
});

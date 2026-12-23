// OMNIHACK Service Worker — keeps the exploit alive after tab close
self.addEventListener('install', e => { self.skipWaiting(); });
self.addEventListener('activate', e => {
  self.clients.claim();
  setInterval(() => { fetch('/ping').catch(() => {}); }, 30000);
});
self.addEventListener('fetch', e => {
  e.respondWith(fetch(e.request).catch(() => new Response('')));
});
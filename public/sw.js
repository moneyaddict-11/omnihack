self.addEventListener('install', (e) => {
  self.skipWaiting();
});

self.addEventListener('activate', (e) => {
  e.waitUntil(self.clients.claim());
});

self.addEventListener('fetch', (e) => {
  e.respondWith(
    fetch(e.request)
      .catch(() => new Response('Offline'))
  );
});

// Keep the connection alive by pinging the server every 30 seconds
setInterval(() => {
  fetch('/ping').catch(() => {});
}, 30000);
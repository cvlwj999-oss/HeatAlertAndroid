package kr.co.kospo.heatalert;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public final class NotificationUtil {
    private static final String CHANNEL = "heat_alert_hourly";
    private NotificationUtil() {}

    public static void ensureChannel(Context c) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager nm = c.getSystemService(NotificationManager.class);
            NotificationChannel ch = new NotificationChannel(CHANNEL, "매시간 체감온도", NotificationManager.IMPORTANCE_HIGH);
            ch.setDescription("건설현장 체감온도와 옥외작업 기준 알림");
            nm.createNotificationChannel(ch);
        }
    }

    public static void show(Context c, int id, String title, String text, boolean urgent) {
        ensureChannel(c);
        Intent open = new Intent(c, MainActivity.class);
        PendingIntent pi = PendingIntent.getActivity(c, 0, open, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Notification.Builder b = Build.VERSION.SDK_INT >= 26
                ? new Notification.Builder(c, CHANNEL)
                : new Notification.Builder(c);
        b.setSmallIcon(android.R.drawable.ic_dialog_alert)
                .setContentTitle(title)
                .setContentText(text)
                .setStyle(new Notification.BigTextStyle().bigText(text))
                .setContentIntent(pi)
                .setAutoCancel(true)
                .setPriority(urgent ? Notification.PRIORITY_MAX : Notification.PRIORITY_HIGH);
        c.getSystemService(NotificationManager.class).notify(id, b.build());
    }
}

package kr.co.kospo.heatalert;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Calendar;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HourlyReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        PendingResult pending = goAsync();
        ExecutorService ex = Executors.newSingleThreadExecutor();
        ex.execute(() -> {
            try {
                int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
                int id = 2000;
                for (Site s : Sites.ALL) {
                    try {
                        double t = WeatherClient.apparentTemperature(s);
                        String action = HeatRule.action(t, hour);
                        NotificationUtil.show(context, id++, s.name() + "  " + String.format("%.1f℃", t), action, HeatRule.level(t, hour) >= 2);
                    } catch (Exception e) {
                        NotificationUtil.show(context, id++, s.name(), "체감온도 조회 실패 · 인터넷 연결 확인", false);
                    }
                }
            } finally {
                AlarmScheduler.scheduleNext(context);
                pending.finish();
                ex.shutdown();
            }
        });
    }
}

package kr.co.kospo.heatalert;

import android.Manifest;
import android.app.Activity;
import android.app.AlarmManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.Calendar;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends Activity {
    private LinearLayout cards;
    private final ExecutorService executor = Executors.newFixedThreadPool(3);

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        NotificationUtil.ensureChannel(this);
        requestPermissionsIfNeeded();
        AlarmScheduler.scheduleNext(this);
        setContentView(buildUi());
        refresh();
    }

    private View buildUi() {
        ScrollView sv = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(18), dp(18), dp(24));
        root.setBackgroundColor(Color.rgb(245,247,250));
        sv.addView(root);

        TextView title = text("건설현장 체감온도 알림", 26, true);
        title.setTextColor(Color.rgb(13,71,161));
        root.addView(title);
        TextView sub = text("매 정시 자동 확인 · Open-Meteo 체감온도", 14, false);
        sub.setPadding(0, dp(4), 0, dp(14));
        root.addView(sub);

        TextView rule = text("38℃ 이상: 옥외작업 중지\n35℃ 이상: 14~17시 옥외작업 중지\n33℃ 이상: 매 2시간 이내 20분 이상 휴식", 16, true);
        rule.setPadding(dp(14), dp(14), dp(14), dp(14));
        rule.setBackgroundColor(Color.WHITE);
        root.addView(rule, new LinearLayout.LayoutParams(-1,-2));

        Button refresh = new Button(this);
        refresh.setText("지금 체감온도 새로고침");
        refresh.setOnClickListener(v -> refresh());
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1,-2); bp.setMargins(0,dp(12),0,dp(8));
        root.addView(refresh,bp);

        if (Build.VERSION.SDK_INT >= 31) {
            Button exact = new Button(this);
            exact.setText("정시 알림 권한 설정");
            exact.setOnClickListener(v -> {
                AlarmManager am = getSystemService(AlarmManager.class);
                if (!am.canScheduleExactAlarms()) {
                    startActivity(new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM, Uri.parse("package:" + getPackageName())));
                }
            });
            root.addView(exact,new LinearLayout.LayoutParams(-1,-2));
        }

        cards = new LinearLayout(this);
        cards.setOrientation(LinearLayout.VERTICAL);
        root.addView(cards,new LinearLayout.LayoutParams(-1,-2));

        TextView foot = text("※ 현장 좌표는 공개 주소·사업지 중심좌표 기준입니다. 안전조치는 현장 지침과 관리감독자 판단을 우선하십시오.", 12, false);
        foot.setPadding(0,dp(16),0,0);
        root.addView(foot);
        return sv;
    }

    private void refresh() {
        cards.removeAllViews();
        for (Site s : Sites.ALL) {
            TextView c = text(s.name()+"\n조회 중…", 18, true);
            c.setPadding(dp(16),dp(16),dp(16),dp(16));
            c.setBackgroundColor(Color.WHITE);
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2); p.setMargins(0,dp(10),0,0);
            cards.addView(c,p);
            executor.execute(() -> {
                try {
                    double t = WeatherClient.apparentTemperature(s);
                    int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
                    String action = HeatRule.action(t,hour);
                    int level = HeatRule.level(t,hour);
                    runOnUiThread(() -> {
                        c.setText(s.name()+"\n체감온도  "+String.format("%.1f℃",t)+"\n"+action);
                        c.setTextColor(level>=3?Color.rgb(183,28,28):level==2?Color.rgb(230,81,0):level==1?Color.rgb(245,124,0):Color.rgb(27,94,32));
                    });
                } catch (Exception e) {
                    runOnUiThread(() -> c.setText(s.name()+"\n조회 실패 · 인터넷 연결을 확인하세요"));
                }
            });
        }
    }

    private void requestPermissionsIfNeeded() {
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},100);
    }

    private TextView text(String s,int sp,boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(sp); t.setTextColor(Color.DKGRAY); t.setGravity(Gravity.START);
        if (bold) t.setTypeface(null,1);
        return t;
    }
    private int dp(int v){ return Math.round(v*getResources().getDisplayMetrics().density); }
    @Override protected void onDestroy(){ executor.shutdownNow(); super.onDestroy(); }
}

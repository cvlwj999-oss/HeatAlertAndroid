package kr.co.kospo.heatalert;

public final class HeatRule {
    private HeatRule() {}
    public static String action(double t, int hour) {
        if (t >= 38.0) return "옥외작업 중지";
        if (t >= 35.0 && hour >= 14 && hour < 17) return "무더위시간대(14~17시) 옥외작업 중지";
        if (t >= 35.0) return "고온 주의 · 작업강도 조정 및 수분섭취";
        if (t >= 33.0) return "매 2시간 이내 20분 이상 휴식 필요";
        return "일반관리 · 물·그늘·휴식 유지";
    }

    public static int level(double t, int hour) {
        if (t >= 38.0) return 3;
        if (t >= 35.0 && hour >= 14 && hour < 17) return 3;
        if (t >= 35.0) return 2;
        if (t >= 33.0) return 1;
        return 0;
    }
}

package kr.co.kospo.heatalert;

import java.util.List;

public final class Sites {
    private Sites() {}
    public static final List<Site> ALL = List.of(
        new Site("안동복합 2호기 건설소", 36.5578, 128.7055),
        new Site("하동복합건설본부", 34.9515, 127.8127),
        new Site("고양창릉건설본부", 37.6496, 126.8788)
    );
}

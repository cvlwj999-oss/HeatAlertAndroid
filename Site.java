package kr.co.kospo.heatalert;

public final class Site {
    private final String name;
    private final double latitude;
    private final double longitude;
    public Site(String name, double latitude, double longitude) {
        this.name = name; this.latitude = latitude; this.longitude = longitude;
    }
    public String name() { return name; }
    public double latitude() { return latitude; }
    public double longitude() { return longitude; }
}

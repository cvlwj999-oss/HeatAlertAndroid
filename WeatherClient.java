package kr.co.kospo.heatalert;

import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public final class WeatherClient {
    private WeatherClient() {}

    public static double apparentTemperature(Site site) throws Exception {
        String u = "https://api.open-meteo.com/v1/forecast?latitude=" + site.latitude()
                + "&longitude=" + site.longitude()
                + "&current=apparent_temperature&timezone=Asia%2FSeoul";
        HttpURLConnection c = (HttpURLConnection) new URL(u).openConnection();
        c.setConnectTimeout(15000);
        c.setReadTimeout(15000);
        c.setRequestProperty("User-Agent", "HeatAlertAndroid/1.0");
        try {
            int code = c.getResponseCode();
            if (code != 200) throw new IllegalStateException("HTTP " + code);
            StringBuilder sb = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(c.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) sb.append(line);
            }
            JSONObject root = new JSONObject(sb.toString());
            return root.getJSONObject("current").getDouble("apparent_temperature");
        } finally {
            c.disconnect();
        }
    }
}

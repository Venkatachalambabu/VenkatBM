package Initilaizer;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class TokenManager {

    // ⚙️ Replace these with your real values (keep them private)
    private static final String REFRESH_TOKEN = "1000.57a027f43d94db6fe476e13933f46f93.a3af712577291be57312ff9641af3d4b";
    private static final String CLIENT_ID = "1000.K38JZB5B9EX0FYSZKXMTBH79LRSIUS";
    private static final String CLIENT_SECRET = "6193488920e206f205b6957d132f535ff246a3a735";

    private static final String TOKEN_URL = "https://accounts.zoho.com/oauth/v2/token";

    public static String getAccessToken() {
        try {
            // 👇 Use refresh_token flow now
            String params = "refresh_token=" + REFRESH_TOKEN
                    + "&client_id=" + CLIENT_ID
                    + "&client_secret=" + CLIENT_SECRET
                    + "&grant_type=refresh_token";

            HttpURLConnection conn = (HttpURLConnection) new URL(TOKEN_URL).openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

            try (OutputStream os = conn.getOutputStream()) {
                os.write(params.getBytes());
                os.flush();
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = in.readLine()) != null) {
                    response.append(line);
                }
                in.close();

                String responseStr = response.toString();
                int start = responseStr.indexOf("\"access_token\":\"") + 16;
                int end = responseStr.indexOf("\"", start);
                String accessToken = responseStr.substring(start, end);

                System.out.println("✅ New Zoho Access Token generated successfully!");
                return accessToken;
            } else {
                System.out.println("❌ Failed to refresh Zoho token. HTTP Code: " + responseCode);
                try (BufferedReader error = new BufferedReader(new InputStreamReader(conn.getErrorStream()))) {
                    error.lines().forEach(System.out::println);
                }
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

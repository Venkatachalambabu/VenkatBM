package Initilaizer;
import java.io.FileInputStream;
import java.util.Properties;
import java.util.List;
import java.util.ArrayList;

public class ConfigReader {
    private static Properties prop;

    public static void loadConfig() {
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/Login.properties");
            prop = new Properties();
            prop.load(fis);
        } catch (Exception e) {
            throw new RuntimeException("❌ Unable to load config.properties file");
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }

    // NEW METHOD — reads LIVE_PRODUCTNAME / TEST_PRODUCTNAME / LOCAL_PRODUCTNAME
    // and returns each product as a List item
    public static List<String> getProductList() {
        String env = get("environment").toUpperCase();         // e.g. "LIVE"
        String key = env + "_PRODUCTNAME";                    // e.g. "LIVE_PRODUCTNAME"
        String raw = get(key);                                // e.g. "Bow Awning,Roller Blind"

        List<String> products = new ArrayList<>();

        if (raw == null || raw.trim().isEmpty()) {
            return products; // return empty list, caller will handle
        }

        for (String name : raw.split(",")) {
            String trimmed = name.trim();
            if (!trimmed.isEmpty()) {
                products.add(trimmed);
            }
        }
        return products;
    }
}
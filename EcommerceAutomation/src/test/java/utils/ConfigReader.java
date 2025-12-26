package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop = new Properties();

    static {
        try {
            InputStream is = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            if (is == null) {
                throw new RuntimeException("❌ config.properties NOT found in resources");
            }

            prop.load(is);
            System.out.println("✅ config.properties loaded successfully");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("❌ Failed to load config.properties");
        }
    }

    public static String getProperty(String key) {
        return prop.getProperty(key);
    }
}

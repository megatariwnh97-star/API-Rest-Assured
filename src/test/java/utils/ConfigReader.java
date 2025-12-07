package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.io.FileOutputStream;

public class ConfigReader {
    private static Properties properties= new Properties();
    private static String configPath = "src/test/resources/config.properties";

    static {
        try {
            FileInputStream file = new FileInputStream(configPath);
            properties.load(file);
            file.close();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties");
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }

    public static void set(String key, String value) {
        try {
            properties.setProperty(key, value);
            FileOutputStream fos = new FileOutputStream(configPath);
            properties.store(fos, null);
            fos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

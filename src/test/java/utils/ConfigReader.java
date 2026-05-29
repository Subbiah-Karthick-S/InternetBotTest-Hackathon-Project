package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;

    public static void loadConfig() {
        properties = new Properties();
        String filePath = System.getProperty("user.dir") + "/src/test/resources/config.properties";

        try {
            FileInputStream file = new FileInputStream(filePath);
            properties.load(file);
            file.close();
        } catch (IOException e) {
            throw new RuntimeException("Config file not found");
        }
    }

    public static String getValue(String key) {
        if (properties == null) {
            loadConfig();
        }
        return properties.getProperty(key);
    }

    public static String getBaseUrl() {
        return getValue("baseUrl");
    }

    public static int getTimeout() {
        return Integer.parseInt(getValue("timeout"));
    }
}

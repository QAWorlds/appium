
package utilities;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties prop = new Properties();

    static {
        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException(
                    "config.properties not found. Check src/main/resources"
                );
            }

            prop.load(input);

            System.out.println("Config loaded successfully!");

        } catch (Exception e) {
            throw new RuntimeException(
                "Unable to load config.properties", e
            );
        }
    }

    public static String get(String key) {
        String value = prop.getProperty(key);

        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException(
                "Missing or empty config property: " + key
            );
        }

        return value.trim();
    }
}

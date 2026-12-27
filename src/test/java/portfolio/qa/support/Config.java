package portfolio.qa.support;

import java.io.IOException;
import java.util.Properties;

public final class Config {
    private static final Properties VALUES = new Properties();

    static {
        try (var input = Config.class.getResourceAsStream("/config.properties")) {
            if (input == null) throw new IllegalStateException("Missing config.properties");
            VALUES.load(input);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private Config() {}

    public static String get(String key) {
        String value = System.getProperty("ui." + key, VALUES.getProperty(key));
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Missing " + key);
        return value;
    }
}

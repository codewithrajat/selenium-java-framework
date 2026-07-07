package com.rajat.selenium.config;

import java.io.InputStream;
import java.util.Properties;

/**
 * Loads configuration from {@code config.properties}, allowing any value to be
 * overridden with a system property (e.g. {@code -DbaseUrl=...}, {@code -Dheadless=false}).
 */
public final class ConfigManager {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = ConfigManager.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new IllegalStateException("config.properties not found on the classpath");
            }
            PROPS.load(in);
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private ConfigManager() {
    }

    public static String get(String key) {
        String override = System.getProperty(key);
        if (override != null && !override.isBlank()) {
            return override;
        }
        return PROPS.getProperty(key);
    }

    public static String baseUrl() {
        return get("baseUrl");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("headless"));
    }
}

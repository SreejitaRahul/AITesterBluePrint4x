package com.salesforce.qa.config;

import com.salesforce.qa.exceptions.FrameworkException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

public final class ConfigurationManager {

    private static final String CONFIG_FILE = "config.properties";
    private static final String ENV_PREFIX = "SF_";
    private static final Properties PROPERTIES = loadProperties();

    private ConfigurationManager() {
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream inputStream = ConfigurationManager.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (inputStream == null) {
                throw new FrameworkException(CONFIG_FILE + " not found on the classpath");
            }
            properties.load(inputStream);
        } catch (IOException exception) {
            throw new FrameworkException("Failed to load " + CONFIG_FILE, exception);
        }
        return properties;
    }

    public static String get(String key) {
        if (key == null || key.trim().isEmpty()) {
            throw new FrameworkException("Configuration key must not be blank");
        }
        String normalizedKey = key.trim();
        String systemValue = System.getProperty(normalizedKey);
        if (isNotBlank(systemValue)) {
            return systemValue.trim();
        }
        String envKey = ENV_PREFIX + normalizedKey.replace('.', '_').toUpperCase(Locale.ROOT);
        String envValue = System.getenv(envKey);
        if (isNotBlank(envValue)) {
            return envValue.trim();
        }
        String fileValue = PROPERTIES.getProperty(normalizedKey);
        if (fileValue != null) {
            return fileValue.trim();
        }
        throw new FrameworkException("Missing configuration key: " + normalizedKey);
    }

    public static String getUrl() {
        String directUrl = System.getProperty("url");
        if (isNotBlank(directUrl)) {
            return directUrl.trim();
        }
        String envUrl = System.getenv(ENV_PREFIX + "URL");
        if (isNotBlank(envUrl)) {
            return envUrl.trim();
        }
        String environment = get("environment");
        String urlKey;
        if ("staging".equalsIgnoreCase(environment)) {
            urlKey = "staging.url";
        } else if ("prod".equalsIgnoreCase(environment)) {
            urlKey = "prod.url";
        } else {
            throw new FrameworkException("Unsupported environment: " + environment + " (expected prod or staging)");
        }
        String url = get(urlKey);
        if (!isNotBlank(url)) {
            throw new FrameworkException("No URL configured for environment '" + environment
                    + "' - set " + urlKey + " or pass -Durl=<url>");
        }
        return url;
    }

    public static int getImplicitTimeout() {
        return getInt("implicit.timeout");
    }

    public static int getExplicitTimeout() {
        return getInt("explicit.timeout");
    }

    public static int getPageLoadTimeout() {
        return getInt("page.load.timeout");
    }

    public static String getBrowser() {
        return get("browser");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static boolean isRememberMe() {
        return Boolean.parseBoolean(get("remember.me"));
    }

    public static String getValidUsername() {
        return get("valid.username");
    }

    public static String getValidPassword() {
        return get("valid.password");
    }

    public static String getInvalidUsername() {
        return get("invalid.username");
    }

    public static String getInvalidPassword() {
        return get("invalid.password");
    }

    public static boolean hasValidCredentials() {
        return isNotBlank(get("valid.username")) && isNotBlank(get("valid.password"));
    }

    public static void validate() {
        getUrl();
        getBrowser();
        getImplicitTimeout();
        getExplicitTimeout();
        getPageLoadTimeout();
        isHeadless();
        isRememberMe();
    }

    private static int getInt(String key) {
        String value = get(key);
        try {
            int parsed = Integer.parseInt(value);
            if (parsed < 0) {
                throw new NumberFormatException("negative value");
            }
            return parsed;
        } catch (NumberFormatException exception) {
            throw new FrameworkException("Invalid integer value for " + key + ": '" + value + "'", exception);
        }
    }

    private static boolean isNotBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }
}

package estudo.selenium.semana5.config;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

/**
 * Le config.properties. Uma system property com o mesmo nome ganha do arquivo.
 * Exemplo: -Dheadless=true
 */
public final class TestConfig {

    private static final Properties PROPERTIES = load();

    private TestConfig() {
    }

    public static String internetBaseUrl() {
        return get("internet.baseUrl");
    }

    public static String seleniumBaseUrl() {
        return get("selenium.baseUrl");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static Duration timeout() {
        return Duration.ofSeconds(Long.parseLong(get("timeout.seconds")));
    }

    public static int windowWidth() {
        return Integer.parseInt(get("window.width"));
    }

    public static int windowHeight() {
        return Integer.parseInt(get("window.height"));
    }

    private static String get(String key) {
        String override = System.getProperty(key);
        if (override != null && !override.isBlank()) {
            return override;
        }
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Configuracao ausente: " + key);
        }
        return value;
    }

    private static Properties load() {
        Properties properties = new Properties();
        try (InputStream input = TestConfig.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException("Arquivo config.properties nao encontrado");
            }
            properties.load(input);
            return properties;
        } catch (IOException e) {
            throw new IllegalStateException("Nao foi possivel ler config.properties", e);
        }
    }
}

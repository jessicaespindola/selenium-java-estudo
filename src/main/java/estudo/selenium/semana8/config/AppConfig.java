package estudo.selenium.semana8.config;

import java.time.Duration;

/**
 * Configuracao da Semana 8.
 * System properties ganham dos valores padrao.
 * Exemplos: -Dheadless=true  -Dgrid.url=http://localhost:4444  -Dbrowser=firefox
 */
public final class AppConfig {

    private AppConfig() {
    }

    public static String browser() {
        return get("browser", "chrome");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("headless", "false"));
    }

    public static String gridUrl() {
        return get("grid.url", "");
    }

    public static boolean useGrid() {
        return !gridUrl().isBlank();
    }

    public static Duration timeout() {
        return Duration.ofSeconds(Long.parseLong(get("timeout.seconds", "5")));
    }

    public static int windowWidth() {
        return Integer.parseInt(get("window.width", "1280"));
    }

    public static int windowHeight() {
        return Integer.parseInt(get("window.height", "800"));
    }

    private static String get(String key, String defaultValue) {
        String override = System.getProperty(key);
        if (override != null && !override.isBlank()) {
            return override;
        }
        return defaultValue;
    }
}

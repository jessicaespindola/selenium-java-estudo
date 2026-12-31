package estudo.selenium.semana8.driver;

import java.net.MalformedURLException;
import java.net.URI;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import estudo.selenium.semana8.config.AppConfig;

/**
 * Cria o driver local ou remoto.
 * Com -Dgrid.url=http://localhost:4444 a sessao vai para o Grid.
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create() {
        return create(false);
    }

    public static WebDriver createWithBidi() {
        return create(true);
    }

    private static WebDriver create(boolean bidi) {
        MutableCapabilities options = options(bidi);
        WebDriver driver = AppConfig.useGrid() ? remote(options) : local(options);
        driver.manage().window().setSize(new Dimension(AppConfig.windowWidth(), AppConfig.windowHeight()));
        return driver;
    }

    private static MutableCapabilities options(boolean bidi) {
        if ("firefox".equalsIgnoreCase(AppConfig.browser())) {
            FirefoxOptions options = new FirefoxOptions();
            if (AppConfig.headless()) {
                options.addArguments("-headless");
            }
            if (bidi) {
                options.setCapability("webSocketUrl", true);
            }
            return options;
        }

        ChromeOptions options = new ChromeOptions();
        if (AppConfig.headless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=" + AppConfig.windowWidth() + "," + AppConfig.windowHeight());
        if (bidi) {
            options.setCapability("webSocketUrl", true);
        }
        return options;
    }

    private static WebDriver local(MutableCapabilities options) {
        if (options instanceof FirefoxOptions firefoxOptions) {
            return new FirefoxDriver(firefoxOptions);
        }
        return new ChromeDriver((ChromeOptions) options);
    }

    private static WebDriver remote(MutableCapabilities options) {
        try {
            return new RemoteWebDriver(URI.create(AppConfig.gridUrl()).toURL(), options);
        } catch (MalformedURLException e) {
            throw new IllegalStateException("grid.url invalida: " + AppConfig.gridUrl(), e);
        }
    }
}

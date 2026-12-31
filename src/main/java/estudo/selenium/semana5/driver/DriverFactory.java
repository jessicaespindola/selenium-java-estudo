package estudo.selenium.semana5.driver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import estudo.selenium.semana5.config.TestConfig;

/**
 * Cria o Chrome a partir da configuracao.
 * Headless e tamanho da janela ficam em config.properties.
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create() {
        ChromeOptions options = new ChromeOptions();
        if (TestConfig.headless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=" + TestConfig.windowWidth() + "," + TestConfig.windowHeight());

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().setSize(new Dimension(TestConfig.windowWidth(), TestConfig.windowHeight()));
        return driver;
    }
}

package estudo.selenium.semana7;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.net.URI;
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * O mesmo Grid pode abrir outro browser.
 * O teste so muda as Options: ChromeOptions ou FirefoxOptions.
 */
public class GridFirefoxTest {

    private WebDriver driver;

    @BeforeEach
    void setup() throws Exception {
        Assumptions.assumeTrue(GridSupport.isUp(),
                "Grid fora do ar. Rode .\\scripts\\start-grid.ps1");

        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--width=1280");
        options.addArguments("--height=800");
        options.setCapability("se:name", "Semana 7 Firefox");
        driver = new RemoteWebDriver(URI.create(GridSupport.GRID_URL).toURL(), options);
    }

    @AfterEach
    void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void abreFormularioNoFirefoxPeloGrid() {
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(By.name("my-text")));

        assertEquals("Web form", driver.getTitle());
    }
}

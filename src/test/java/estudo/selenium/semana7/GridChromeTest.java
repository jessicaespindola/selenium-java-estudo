package estudo.selenium.semana7;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import estudo.selenium.semana5.pages.LoginPage;
import estudo.selenium.semana5.pages.SecurePage;

/**
 * Semana 7: o teste nao abre o Chrome direto.
 * Ele pede uma sessao ao Grid em http://localhost:4444.
 */
public class GridChromeTest {

    private WebDriver driver;

    @BeforeEach
    void setup() throws Exception {
        Assumptions.assumeTrue(GridSupport.isUp(),
                "Grid fora do ar. Rode .\\scripts\\start-grid.ps1");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1280,800");
        options.setCapability("se:name", "Semana 7 Chrome");
        driver = new RemoteWebDriver(URI.create(GridSupport.GRID_URL).toURL(), options);
    }

    @AfterEach
    void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void abreFormularioPeloGrid() {
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        new WebDriverWait(driver, java.time.Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(By.name("my-text")));

        assertEquals("Web form", driver.getTitle());
        assertTrue(driver.findElement(By.name("my-text")).isDisplayed());
    }

    @Test
    void loginDaSemana5RodaNoGrid() {
        SecurePage secure = new LoginPage(driver)
                .open()
                .loginAs("tomsmith", "SuperSecretPassword!");

        assertTrue(secure.flashMessage().contains("You logged into a secure area!"));
    }
}

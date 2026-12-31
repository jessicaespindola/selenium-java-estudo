package estudo.selenium.semana2;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

/**
 * Fluxo de login em um site de pratica.
 * Usuario e senha sao os publicados na propria pagina.
 */
public class LoginTest extends ChromeTest {

    @Test
    void entraNaAreaSegura() {
        driver.get("https://the-internet.herokuapp.com/login");

        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        String flash = driver.findElement(By.id("flash")).getText();
        assertTrue(flash.contains("You logged into a secure area!"));
        assertTrue(driver.getCurrentUrl().contains("/secure"));
    }
}

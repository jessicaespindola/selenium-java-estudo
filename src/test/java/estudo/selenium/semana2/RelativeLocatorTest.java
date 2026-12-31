package estudo.selenium.semana2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;

/**
 * Relative locators do Selenium 4: acham o elemento pela posicao na tela,
 * nao so pelo DOM. Uteis quando o campo nao tem id.
 */
public class RelativeLocatorTest extends ChromeTest {

    @Test
    void encontraPasswordAbaixoDoCampoDeTexto() {
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        WebElement password = driver.findElement(
                RelativeLocator.with(By.cssSelector("input[type='password']"))
                        .below(By.id("my-text-id")));

        assertEquals("my-password", password.getAttribute("name"));

        WebElement textAbovePassword = driver.findElement(
                RelativeLocator.with(By.id("my-text-id"))
                        .above(By.name("my-password")));

        assertEquals("my-text-id", textAbovePassword.getAttribute("id"));
    }
}

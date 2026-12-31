package estudo.selenium.semana2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * O mesmo campo de texto localizado de quatro jeitos.
 * Prefira id quando existir; CSS costuma ser o proximo mais estavel.
 */
public class LocatorsTest extends ChromeTest {

    private static final String FORM = "https://www.selenium.dev/selenium/web/web-form.html";

    @BeforeEach
    void openForm() {
        driver.get(FORM);
    }

    @Test
    void encontraCampoPorIdNameCssEXpath() {
        WebElement byId = driver.findElement(By.id("my-text-id"));
        WebElement byName = driver.findElement(By.name("my-text"));
        WebElement byCss = driver.findElement(By.cssSelector("input[name='my-text']"));
        WebElement byXpath = driver.findElement(By.xpath("//input[@id='my-text-id']"));

        assertEquals(byId, byName);
        assertEquals(byId, byCss);
        assertEquals(byId, byXpath);
        assertEquals("myvalue", byId.getAttribute("myprop"));
        assertTrue(byId.isDisplayed());
    }

    @Test
    void encontraLinkPeloTexto() {
        WebElement link = driver.findElement(By.linkText("Return to index"));

        assertTrue(link.getAttribute("href").endsWith("/index.html"));
        link.click();

        assertEquals("Index of Available Pages", driver.getTitle());
    }
}

package estudo.selenium.semana2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WindowType;

/**
 * Contextos fora da pagina principal: alert, iframe e nova aba.
 */
public class AlertsFramesWindowsTest extends ChromeTest {

    @Test
    void aceitaAlertELeTexto() {
        driver.get("https://www.selenium.dev/selenium/web/alerts.html");

        driver.findElement(By.id("alert")).click();
        Alert alert = driver.switchTo().alert();

        assertEquals("cheese", alert.getText());
        alert.accept();
    }

    @Test
    void respondePrompt() {
        driver.get("https://www.selenium.dev/selenium/web/alerts.html");

        driver.findElement(By.id("prompt")).click();
        Alert prompt = driver.switchTo().alert();
        prompt.sendKeys("Semana 2");
        prompt.accept();

        assertEquals("Semana 2", driver.findElement(By.id("text")).getText());
    }

    @Test
    void entraNoIframeEVoltaParaAPagina() {
        driver.get("https://www.selenium.dev/selenium/web/iframes.html");

        assertEquals("This is the heading", driver.findElement(By.id("iframe_page_heading")).getText());

        driver.switchTo().frame("iframe1");
        driver.findElement(By.id("email")).sendKeys("estudo@selenium.local");
        assertEquals("estudo@selenium.local", driver.findElement(By.id("email")).getAttribute("value"));

        driver.switchTo().defaultContent();
        assertTrue(driver.findElement(By.id("iframe_page_heading")).isDisplayed());
    }

    @Test
    void abreNovaAbaEVolta() {
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        String original = driver.getWindowHandle();

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.selenium.dev/selenium/web/blank.html");
        assertEquals("blank", driver.getTitle());

        driver.close();
        driver.switchTo().window(original);
        assertEquals("Web form", driver.getTitle());
    }
}

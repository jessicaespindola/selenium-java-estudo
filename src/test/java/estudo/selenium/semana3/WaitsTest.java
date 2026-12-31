package estudo.selenium.semana3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Semana 3: o elemento atrasado nao esta pronto no instante do clique.
 * Thread.sleep chuta um tempo. Implicit, explicit e fluent esperam a condicao.
 */
public class WaitsTest extends ChromeTest {

    private static final String DYNAMIC = "https://www.selenium.dev/selenium/web/dynamic.html";

    @Test
    void buscaImediataFalhaQuandoACaixaAindaNaoExiste() {
        driver.get(DYNAMIC);
        driver.findElement(By.id("adder")).click();

        assertThrows(NoSuchElementException.class, () -> driver.findElement(By.id("box0")));
    }

    @Test
    void esperaImplicitaEncontraACaixaAtrasada() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.get(DYNAMIC);
        driver.findElement(By.id("adder")).click();

        WebElement box = driver.findElement(By.id("box0"));

        assertEquals("redbox", box.getDomAttribute("class"));
    }

    @Test
    void esperaExplicitaAguardaCampoFicarVisivel() {
        driver.get(DYNAMIC);
        WebElement revealed = driver.findElement(By.id("revealed"));
        driver.findElement(By.id("reveal")).click();

        Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(d -> revealed.isDisplayed());

        revealed.sendKeys("Displayed");
        assertEquals("Displayed", revealed.getDomProperty("value"));
    }

    @Test
    void fluentWaitIgnoraCampoAindaNaoInterativo() {
        driver.get(DYNAMIC);
        WebElement revealed = driver.findElement(By.id("revealed"));
        driver.findElement(By.id("reveal")).click();

        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(2))
                .pollingEvery(Duration.ofMillis(300))
                .ignoring(ElementNotInteractableException.class);

        wait.until(d -> {
            revealed.sendKeys("Displayed");
            return true;
        });

        assertEquals("Displayed", revealed.getDomProperty("value"));
    }

    @Test
    void expectedConditionsNoFormulario() {
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        driver.findElement(By.id("my-text-id")).sendKeys("Semana 3");
        driver.findElement(By.cssSelector("button")).click();

        Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.titleIs("Web form - target page"));
        WebElement message = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("message")));
        wait.until(ExpectedConditions.visibilityOf(message));
        wait.until(ExpectedConditions.textToBePresentInElement(message, "Received!"));

        assertEquals("Received!", message.getText());
    }

    @Test
    void esperaExplicitaNoCarregamentoAjax() {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");
        driver.findElement(By.cssSelector("#start button")).click();

        Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loading")));
        WebElement finish = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));

        assertEquals("Hello World!", finish.getText());
        assertTrue(finish.isDisplayed());
    }
}

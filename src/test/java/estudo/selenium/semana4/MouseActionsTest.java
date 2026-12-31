package estudo.selenium.semana4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Mouse: hover, clique duplo, clique direito e drag and drop.
 * Sempre termine a cadeia com perform().
 */
public class MouseActionsTest extends ChromeTest {

    private static final String PAGE = "https://www.selenium.dev/selenium/web/mouse_interaction.html";

    @BeforeEach
    void openPage() {
        driver.get(PAGE);
    }

    @Test
    void hoverMostraStatus() {
        WebElement hoverable = driver.findElement(By.id("hover"));

        new Actions(driver)
                .moveToElement(hoverable)
                .perform();

        wait.until(ExpectedConditions.textToBe(By.id("move-status"), "hovered"));
        assertEquals("hovered", driver.findElement(By.id("move-status")).getText());
    }

    @Test
    void doubleClickAtualizaStatus() {
        WebElement clickable = driver.findElement(By.id("clickable"));

        new Actions(driver)
                .doubleClick(clickable)
                .perform();

        wait.until(ExpectedConditions.textToBe(By.id("click-status"), "double-clicked"));
        assertEquals("double-clicked", driver.findElement(By.id("click-status")).getText());
    }

    @Test
    void contextClickAtualizaStatus() {
        WebElement clickable = driver.findElement(By.id("clickable"));

        new Actions(driver)
                .contextClick(clickable)
                .perform();

        wait.until(ExpectedConditions.textToBe(By.id("click-status"), "context-clicked"));
        assertEquals("context-clicked", driver.findElement(By.id("click-status")).getText());
    }

    @Test
    void dragAndDropSoltaNoAlvo() {
        WebElement draggable = driver.findElement(By.id("draggable"));
        WebElement droppable = driver.findElement(By.id("droppable"));

        new Actions(driver)
                .dragAndDrop(draggable, droppable)
                .perform();

        wait.until(ExpectedConditions.textToBe(By.id("drop-status"), "dropped"));
        assertEquals("dropped", driver.findElement(By.id("drop-status")).getText());
    }

    @Test
    void hoverRevelaLinkEClicaNoPerfil() {
        driver.get("https://the-internet.herokuapp.com/hovers");

        WebElement avatar = driver.findElement(By.cssSelector(".figure img"));
        new Actions(driver)
                .moveToElement(avatar)
                .perform();

        WebElement caption = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".figure .figcaption")));
        assertTrue(caption.getText().contains("name: user1"));

        caption.findElement(By.linkText("View profile")).click();
        wait.until(ExpectedConditions.urlContains("/users/1"));
        assertTrue(driver.getCurrentUrl().contains("/users/1"));
    }
}

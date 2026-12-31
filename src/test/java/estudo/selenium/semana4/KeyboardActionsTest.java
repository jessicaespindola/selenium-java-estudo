package estudo.selenium.semana4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

/**
 * Teclado: SHIFT segura a tecla, keyUp solta.
 * resetInputState libera teclas e botoes que ficaram pressionados.
 */
public class KeyboardActionsTest extends ChromeTest {

    @Test
    void shiftDigitaMaiusculaEDepoisMinuscula() {
        driver.get("https://www.selenium.dev/selenium/web/single_text_input.html");

        new Actions(driver)
                .keyDown(Keys.SHIFT)
                .sendKeys("semana")
                .keyUp(Keys.SHIFT)
                .sendKeys(" 4")
                .perform();

        WebElement textField = driver.findElement(By.id("textInput"));
        assertEquals("SEMANA 4", textField.getAttribute("value"));
    }

    @Test
    void resetInputStateSoltaShiftPreso() {
        driver.get("https://www.selenium.dev/selenium/web/mouse_interaction.html");
        WebElement clickable = driver.findElement(By.id("clickable"));

        Actions actions = new Actions(driver);
        actions.clickAndHold(clickable)
                .keyDown(Keys.SHIFT)
                .sendKeys("a")
                .perform();

        ((RemoteWebDriver) driver).resetInputState();

        actions.sendKeys("a").perform();

        String value = clickable.getAttribute("value");
        assertEquals("A", String.valueOf(value.charAt(0)));
        assertEquals("a", String.valueOf(value.charAt(1)));
    }
}

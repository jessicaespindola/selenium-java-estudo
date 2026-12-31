package estudo.selenium.semana2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/**
 * Controles comuns de formulario: texto, select, checkbox, radio,
 * campo desabilitado e somente leitura.
 */
public class FormControlsTest extends ChromeTest {

    @BeforeEach
    void openForm() {
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
    }

    @Test
    void limpaEDigitaNoCampoDeTexto() {
        WebElement textBox = driver.findElement(By.id("my-text-id"));

        textBox.sendKeys("primeiro");
        assertEquals("primeiro", textBox.getAttribute("value"));

        textBox.clear();
        textBox.sendKeys("Semana 2");
        assertEquals("Semana 2", textBox.getAttribute("value"));
    }

    @Test
    void selecionaOpcaoDoDropdown() {
        Select dropdown = new Select(driver.findElement(By.name("my-select")));

        dropdown.selectByVisibleText("Two");

        assertEquals("2", dropdown.getFirstSelectedOption().getAttribute("value"));
        assertEquals("Two", dropdown.getFirstSelectedOption().getText());
    }

    @Test
    void marcaCheckboxERadio() {
        WebElement checkedBox = driver.findElement(By.id("my-check-1"));
        WebElement defaultBox = driver.findElement(By.id("my-check-2"));
        WebElement defaultRadio = driver.findElement(By.id("my-radio-2"));

        assertTrue(checkedBox.isSelected());
        assertFalse(defaultBox.isSelected());

        defaultBox.click();
        checkedBox.click();
        defaultRadio.click();

        assertTrue(defaultBox.isSelected());
        assertFalse(checkedBox.isSelected());
        assertTrue(defaultRadio.isSelected());
        assertFalse(driver.findElement(By.id("my-radio-1")).isSelected());
    }

    @Test
    void leEstadoDeCamposDisabledEReadonly() {
        WebElement disabled = driver.findElement(By.name("my-disabled"));
        WebElement readonly = driver.findElement(By.name("my-readonly"));

        assertFalse(disabled.isEnabled());
        assertTrue(readonly.isEnabled());
        assertEquals("Readonly input", readonly.getAttribute("value"));
        assertEquals("true", readonly.getAttribute("readonly"));
    }
}

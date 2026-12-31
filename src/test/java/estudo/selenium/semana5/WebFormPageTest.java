package estudo.selenium.semana5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import estudo.selenium.semana5.pages.SubmittedFormPage;
import estudo.selenium.semana5.pages.WebFormPage;

public class WebFormPageTest extends BaseTest {

    @Test
    void enviaFormularioPelaPagina() {
        WebFormPage form = new WebFormPage(driver).open();
        assertEquals("Web form", form.title());

        SubmittedFormPage submitted = form.submitWithText("Semana 5");
        assertEquals("Received!", submitted.message());
    }
}

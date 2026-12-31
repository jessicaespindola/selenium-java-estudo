package estudo.selenium.semana8;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import estudo.selenium.semana8.pages.FormPage;
import estudo.selenium.semana8.pages.LoginPage;

public class FormTest extends BaseTest {

    @Test
    void enviaFormularioDeContato() {
        FormPage form = new LoginPage(driver, app.baseUrl())
                .open()
                .loginAs("demo", "selenium4")
                .openForm()
                .send("Jessica", "jessica@estudo.local", "Quero praticar Selenium 4.");

        assertEquals("Mensagem enviada por Jessica.", form.successMessage());
    }
}

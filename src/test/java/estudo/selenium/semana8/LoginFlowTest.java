package estudo.selenium.semana8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import estudo.selenium.semana8.pages.CatalogPage;
import estudo.selenium.semana8.pages.LoginPage;

public class LoginFlowTest extends BaseTest {

    @Test
    void loginValidoAbreCatalogo() {
        CatalogPage catalog = new LoginPage(driver, app.baseUrl())
                .open()
                .loginAs("demo", "selenium4");

        assertEquals("Ola, demo", catalog.welcomeMessage());
        assertEquals(5, catalog.visibleProducts().size());
    }

    @Test
    void senhaErradaMostraErro() {
        LoginPage login = new LoginPage(driver, app.baseUrl())
                .open()
                .loginExpectingFailure("demo", "errada");

        assertTrue(login.errorMessage().contains("invalidos"));
    }

    @Test
    void logoutVoltaParaLogin() {
        LoginPage login = new LoginPage(driver, app.baseUrl())
                .open()
                .loginAs("demo", "selenium4")
                .logout();

        login.open();
        assertTrue(driver.getCurrentUrl().contains("login.html"));
    }
}

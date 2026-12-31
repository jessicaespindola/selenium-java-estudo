package estudo.selenium.semana5;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import estudo.selenium.semana5.pages.LoginPage;
import estudo.selenium.semana5.pages.SecurePage;

/**
 * O teste fala a linguagem do usuario: abrir, logar, conferir, sair.
 * Locators e cliques ficam nas paginas.
 */
public class LoginPageTest extends BaseTest {

    @Test
    void loginValidoAbreAreaSegura() {
        SecurePage secure = new LoginPage(driver)
                .open()
                .loginAs("tomsmith", "SuperSecretPassword!");

        assertTrue(secure.flashMessage().contains("You logged into a secure area!"));
    }

    @Test
    void senhaErradaMostraErro() {
        LoginPage login = new LoginPage(driver)
                .open()
                .loginExpectingFailure("tomsmith", "senha-errada");

        assertTrue(login.flashMessage().contains("Your password is invalid!"));
    }

    @Test
    void logoutVoltaParaLogin() {
        LoginPage login = new LoginPage(driver)
                .open()
                .loginAs("tomsmith", "SuperSecretPassword!")
                .logout();

        assertTrue(login.flashMessage().contains("You logged out of the secure area!"));
    }
}

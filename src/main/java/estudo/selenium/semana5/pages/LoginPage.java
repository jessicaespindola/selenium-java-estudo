package estudo.selenium.semana5.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import estudo.selenium.semana5.config.TestConfig;

public class LoginPage extends BasePage {

    private static final By USERNAME = By.id("username");
    private static final By PASSWORD = By.id("password");
    private static final By SUBMIT = By.cssSelector("button[type='submit']");
    private static final By FLASH = By.id("flash");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(TestConfig.internetBaseUrl() + "/login");
        visible(USERNAME);
        return this;
    }

    public SecurePage loginAs(String username, String password) {
        submit(username, password);
        return new SecurePage(driver);
    }

    public LoginPage loginExpectingFailure(String username, String password) {
        submit(username, password);
        visible(FLASH);
        return this;
    }

    public String flashMessage() {
        return visible(FLASH).getText();
    }

    private void submit(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(SUBMIT);
    }
}

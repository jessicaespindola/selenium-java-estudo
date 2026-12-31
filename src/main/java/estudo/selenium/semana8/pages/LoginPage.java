package estudo.selenium.semana8.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private static final By USERNAME = By.id("username");
    private static final By PASSWORD = By.id("password");
    private static final By SUBMIT = By.id("login");
    private static final By ERROR = By.id("error");

    public LoginPage(WebDriver driver, String baseUrl) {
        super(driver, baseUrl);
    }

    public LoginPage open() {
        driver.get(baseUrl + "/login.html");
        visible(USERNAME);
        return this;
    }

    public CatalogPage loginAs(String username, String password) {
        submit(username, password);
        wait.until(ExpectedConditions.urlContains("catalog.html"));
        return new CatalogPage(driver, baseUrl);
    }

    public LoginPage loginExpectingFailure(String username, String password) {
        submit(username, password);
        visible(ERROR);
        return this;
    }

    public String errorMessage() {
        return visible(ERROR).getText();
    }

    private void submit(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(SUBMIT);
    }
}

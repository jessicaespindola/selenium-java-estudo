package estudo.selenium.semana8.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FormPage extends BasePage {

    private static final By NAME = By.id("name");
    private static final By EMAIL = By.id("email");
    private static final By MESSAGE = By.id("message");
    private static final By SEND = By.id("send");
    private static final By SUCCESS = By.id("success");

    public FormPage(WebDriver driver, String baseUrl) {
        super(driver, baseUrl);
        wait.until(ExpectedConditions.urlContains("form.html"));
        visible(NAME);
    }

    public FormPage send(String name, String email, String message) {
        type(NAME, name);
        type(EMAIL, email);
        type(MESSAGE, message);
        click(SEND);
        visible(SUCCESS);
        return this;
    }

    public String successMessage() {
        return visible(SUCCESS).getText();
    }
}

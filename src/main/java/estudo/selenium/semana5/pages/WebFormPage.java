package estudo.selenium.semana5.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import estudo.selenium.semana5.config.TestConfig;

public class WebFormPage extends BasePage {

    private static final By TEXT = By.id("my-text-id");
    private static final By SUBMIT = By.cssSelector("button");

    public WebFormPage(WebDriver driver) {
        super(driver);
    }

    public WebFormPage open() {
        driver.get(TestConfig.seleniumBaseUrl() + "/web-form.html");
        visible(TEXT);
        return this;
    }

    public String title() {
        return driver.getTitle();
    }

    public SubmittedFormPage submitWithText(String text) {
        type(TEXT, text);
        click(SUBMIT);
        return new SubmittedFormPage(driver);
    }
}

package estudo.selenium.semana5.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SubmittedFormPage extends BasePage {

    private static final By MESSAGE = By.id("message");

    public SubmittedFormPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.titleIs("Web form - target page"));
        visible(MESSAGE);
    }

    public String message() {
        return visible(MESSAGE).getText();
    }
}

package estudo.selenium.semana5.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SecurePage extends BasePage {

    private static final By FLASH = By.id("flash");
    private static final By LOGOUT = By.cssSelector("a[href='/logout']");

    public SecurePage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.urlContains("/secure"));
        visible(FLASH);
    }

    public String flashMessage() {
        return visible(FLASH).getText();
    }

    public LoginPage logout() {
        click(LOGOUT);
        return new LoginPage(driver);
    }
}

package estudo.selenium.semana8.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CatalogPage extends BasePage {

    private static final By WELCOME = By.id("welcome");
    private static final By SEARCH = By.id("search");
    private static final By PRODUCTS = By.cssSelector(".product:not([hidden])");
    private static final By EMPTY = By.id("empty");
    private static final By OPEN_FORM = By.id("open-form");
    private static final By LOGOUT = By.id("logout");

    public CatalogPage(WebDriver driver, String baseUrl) {
        super(driver, baseUrl);
        wait.until(ExpectedConditions.urlContains("catalog.html"));
        visible(WELCOME);
    }

    public String welcomeMessage() {
        return visible(WELCOME).getText();
    }

    public CatalogPage search(String term) {
        type(SEARCH, term);
        return this;
    }

    public List<String> visibleProducts() {
        return driver.findElements(PRODUCTS).stream()
                .map(WebElement::getText)
                .toList();
    }

    public boolean emptyMessageVisible() {
        return visible(EMPTY).isDisplayed();
    }

    public FormPage openForm() {
        click(OPEN_FORM);
        return new FormPage(driver, baseUrl);
    }

    public LoginPage logout() {
        click(LOGOUT);
        wait.until(ExpectedConditions.urlContains("login.html"));
        return new LoginPage(driver, baseUrl);
    }
}

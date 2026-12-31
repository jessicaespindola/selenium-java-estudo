package estudo.selenium.semana8;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import estudo.selenium.semana8.driver.DriverFactory;

@ExtendWith(ScreenshotOnFailure.class)
public abstract class BaseTest {

    protected static AppServer app;
    protected WebDriver driver;

    @BeforeAll
    static void startApp() {
        app = AppServer.start();
    }

    @AfterAll
    static void stopApp() {
        if (app != null) {
            app.stop();
        }
    }

    @BeforeEach
    void setup() {
        driver = createDriver();
    }

    protected WebDriver createDriver() {
        return DriverFactory.create();
    }

    void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    void saveFailureEvidence(String testName) {
        if (driver == null) {
            return;
        }
        try {
            Path folder = Path.of("target", "screenshots");
            Files.createDirectories(folder);
            String safeName = testName.replaceAll("[^a-zA-Z0-9-_]", "_");

            Path screenshot = folder.resolve(safeName + ".png");
            Files.write(screenshot, ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));

            Path html = folder.resolve(safeName + ".html");
            Files.writeString(html, driver.getPageSource());
        } catch (IOException e) {
            throw new IllegalStateException("Nao foi possivel salvar evidencia da falha", e);
        }
    }
}

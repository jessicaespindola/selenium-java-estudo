package estudo.selenium.semana3;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Base da Semana 3: o Chrome abre sem implicit wait.
 * Assim cada teste escolhe a estrategia de espera de proposito.
 * Nao misture implicit wait com WebDriverWait.
 */
public abstract class ChromeTest {

    protected WebDriver driver;

    @BeforeEach
    void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterEach
    void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

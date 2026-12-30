package estudo.selenium.semana1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Semana 1: os oito comandos que aparecem em quase toda sessao Selenium.
 *
 * 1. Abrir o driver
 * 2. Navegar para uma pagina
 * 3. Ler informacao do browser
 * 4. Definir uma estrategia de espera
 * 5. Encontrar elementos
 * 6. Agir sobre um elemento
 * 7. Ler informacao do elemento
 * 8. Encerrar a sessao com quit()
 *
 * Nao e preciso baixar ChromeDriver. O Selenium Manager resolve o driver.
 */
public class FirstScript {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.selenium.dev/selenium/web/web-form.html");

            String title = driver.getTitle();
            System.out.println("Titulo: " + title);

            driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));

            WebElement textBox = driver.findElement(By.name("my-text"));
            WebElement submitButton = driver.findElement(By.cssSelector("button"));

            textBox.sendKeys("Semana 1");
            submitButton.click();

            WebElement message = driver.findElement(By.id("message"));
            System.out.println("Mensagem: " + message.getText());
        } finally {
            driver.quit();
        }
    }
}

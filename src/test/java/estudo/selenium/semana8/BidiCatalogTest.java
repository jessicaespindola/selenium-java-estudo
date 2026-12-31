package estudo.selenium.semana8;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.log.ConsoleLogEntry;
import org.openqa.selenium.bidi.module.LogInspector;

import estudo.selenium.semana8.driver.DriverFactory;
import estudo.selenium.semana8.pages.LoginPage;

/**
 * Um fluxo da aplicacao tambem pode ser observado pelo BiDi.
 */
public class BidiCatalogTest extends BaseTest {

    @Override
    protected WebDriver createDriver() {
        return DriverFactory.createWithBidi();
    }

    @Test
    void buscaRegistraLogNoConsole() throws Exception {
        try (LogInspector logInspector = new LogInspector(driver)) {
            CompletableFuture<ConsoleLogEntry> future = new CompletableFuture<>();
            logInspector.onConsoleEntry(entry -> {
                if (entry.getText().contains("busca:grid")) {
                    future.complete(entry);
                }
            });

            new LoginPage(driver, app.baseUrl())
                    .open()
                    .loginAs("demo", "selenium4")
                    .search("grid");

            ConsoleLogEntry entry = future.get(5, TimeUnit.SECONDS);
            assertEquals("busca:grid resultados:1", entry.getText());
        }
    }
}

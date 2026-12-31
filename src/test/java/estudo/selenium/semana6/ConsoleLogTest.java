package estudo.selenium.semana6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.bidi.log.ConsoleLogEntry;
import org.openqa.selenium.bidi.log.JavascriptLogEntry;
import org.openqa.selenium.bidi.log.LogLevel;
import org.openqa.selenium.bidi.module.LogInspector;

/**
 * BiDi escuta o console enquanto o teste roda.
 * O WebDriver classico so ve o DOM.
 */
public class ConsoleLogTest extends BidiChromeTest {

    private static final String PAGE = "https://www.selenium.dev/selenium/web/bidi/logEntryAdded.html";

    @Test
    void capturaConsoleLog() throws Exception {
        try (LogInspector logInspector = new LogInspector(driver)) {
            CompletableFuture<ConsoleLogEntry> future = new CompletableFuture<>();
            logInspector.onConsoleEntry(future::complete);

            driver.get(PAGE);
            driver.findElement(By.id("consoleLog")).click();

            ConsoleLogEntry entry = future.get(5, TimeUnit.SECONDS);
            assertEquals("Hello, world!", entry.getText());
        }
    }

    @Test
    void capturaErroDeJavaScript() throws Exception {
        try (LogInspector logInspector = new LogInspector(driver)) {
            CompletableFuture<JavascriptLogEntry> future = new CompletableFuture<>();
            logInspector.onJavaScriptException(future::complete);

            driver.get(PAGE);
            driver.findElement(By.id("jsException")).click();

            JavascriptLogEntry entry = future.get(5, TimeUnit.SECONDS);
            assertEquals("Error: Not working", entry.getText());
        }
    }

    @Test
    void falhaSeAPaginaEmitirErroNoConsole() throws Exception {
        CopyOnWriteArrayList<ConsoleLogEntry> errors = new CopyOnWriteArrayList<>();

        try (LogInspector logInspector = new LogInspector(driver)) {
            logInspector.onConsoleEntry(entry -> {
                if (entry.getLevel() == LogLevel.ERROR) {
                    errors.add(entry);
                }
            });

            driver.get(PAGE);
            driver.findElement(By.id("consoleLog")).click();
            TimeUnit.MILLISECONDS.sleep(500);

            assertTrue(errors.isEmpty(), "A pagina nao deveria emitir console.error neste fluxo");
        }
    }
}

package estudo.selenium.semana6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.bidi.module.Network;
import org.openqa.selenium.bidi.network.BeforeRequestSent;

/**
 * BiDi observa o trafego da pagina: metodo, URL e o momento do request.
 */
public class NetworkTest extends BidiChromeTest {

    @Test
    void observaRequestDoFormulario() throws Exception {
        try (Network network = new Network(driver)) {
            CompletableFuture<BeforeRequestSent> future = new CompletableFuture<>();
            network.onBeforeRequestSent(future::complete);

            driver.get("https://www.selenium.dev/selenium/web/web-form.html");

            BeforeRequestSent request = future.get(5, TimeUnit.SECONDS);
            assertEquals("get", request.getRequest().getMethod().toLowerCase());
            assertTrue(request.getRequest().getUrl().contains("web-form.html"));
        }
    }

    @Test
    void listaUrlsPedidasNoCarregamento() throws Exception {
        CopyOnWriteArrayList<String> urls = new CopyOnWriteArrayList<>();

        try (Network network = new Network(driver)) {
            network.onBeforeRequestSent(request -> urls.add(request.getRequest().getUrl()));

            driver.get("https://www.selenium.dev/selenium/web/web-form.html");
            TimeUnit.SECONDS.sleep(2);

            assertTrue(urls.stream().anyMatch(url -> url.contains("web-form.html")));
        }
    }
}

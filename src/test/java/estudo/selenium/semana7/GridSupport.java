package estudo.selenium.semana7;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * O Grid precisa estar no ar para os testes da Semana 7.
 * Se nao estiver, o teste e pulado e o restante da suite continua.
 */
public final class GridSupport {

    public static final String GRID_URL = System.getProperty("grid.url", "http://localhost:4444");

    private GridSupport() {
    }

    public static boolean isUp() {
        try {
            HttpRequest request = HttpRequest.newBuilder(URI.create(GRID_URL + "/status"))
                    .timeout(Duration.ofSeconds(2))
                    .GET()
                    .build();
            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200 && response.body().contains("\"ready\": true");
        } catch (Exception e) {
            return false;
        }
    }
}

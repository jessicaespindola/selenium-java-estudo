package estudo.selenium.semana8;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

import com.sun.net.httpserver.HttpServer;

/**
 * Serve a mini aplicacao local em uma porta livre.
 * Assim o Grid tambem consegue abrir as paginas por HTTP.
 */
public final class AppServer {

    private final HttpServer server;

    private AppServer(HttpServer server) {
        this.server = server;
    }

    public static AppServer start() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
            server.createContext("/", exchange -> {
                String path = exchange.getRequestURI().getPath();
                if (path == null || path.equals("/")) {
                    path = "/login.html";
                }
                String resource = "app" + path;
                try (InputStream input = AppServer.class.getClassLoader().getResourceAsStream(resource)) {
                    if (input == null) {
                        byte[] missing = "Nao encontrado".getBytes(StandardCharsets.UTF_8);
                        exchange.sendResponseHeaders(404, missing.length);
                        try (OutputStream output = exchange.getResponseBody()) {
                            output.write(missing);
                        }
                        return;
                    }
                    byte[] body = input.readAllBytes();
                    exchange.getResponseHeaders().add("Content-Type", contentType(path));
                    exchange.sendResponseHeaders(200, body.length);
                    try (OutputStream output = exchange.getResponseBody()) {
                        output.write(body);
                    }
                }
            });
            server.start();
            return new AppServer(server);
        } catch (IOException e) {
            throw new IllegalStateException("Nao foi possivel subir a aplicacao local", e);
        }
    }

    public String baseUrl() {
        return "http://127.0.0.1:" + server.getAddress().getPort();
    }

    public void stop() {
        server.stop(0);
    }

    private static String contentType(String path) {
        if (path.endsWith(".css")) {
            return "text/css; charset=UTF-8";
        }
        return "text/html; charset=UTF-8";
    }
}

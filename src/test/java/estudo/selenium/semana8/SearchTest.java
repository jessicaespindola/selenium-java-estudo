package estudo.selenium.semana8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import estudo.selenium.semana8.pages.CatalogPage;
import estudo.selenium.semana8.pages.LoginPage;

public class SearchTest extends BaseTest {

    @Test
    void buscaFiltraProdutos() {
        CatalogPage catalog = new LoginPage(driver, app.baseUrl())
                .open()
                .loginAs("demo", "selenium4")
                .search("grid");

        List<String> products = catalog.visibleProducts();
        assertEquals(List.of("Selenium Grid"), products);
    }

    @Test
    void buscaSemResultadoMostraAviso() {
        CatalogPage catalog = new LoginPage(driver, app.baseUrl())
                .open()
                .loginAs("demo", "selenium4")
                .search("xyz");

        assertTrue(catalog.visibleProducts().isEmpty());
        assertTrue(catalog.emptyMessageVisible());
    }
}

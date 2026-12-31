package estudo.selenium.semana4;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

/**
 * Scroll: Actions nao rola a pagina sozinha ate o elemento.
 * scrollToElement (Selenium 4.2+) coloca o alvo na viewport.
 */
public class WheelActionsTest extends ChromeTest {

    private static final String PAGE =
            "https://www.selenium.dev/selenium/web/scrolling_tests/frame_with_nested_scrolling_frame_out_of_view.html";

    @Test
    void scrollToElementTrazIframeParaAViewport() {
        driver.get(PAGE);
        WebElement iframe = driver.findElement(By.tagName("iframe"));

        assertFalse(inViewport(iframe));

        new Actions(driver)
                .scrollToElement(iframe)
                .perform();

        assertTrue(inViewport(iframe));
    }

    @Test
    void scrollByAmountDesceAteOFooter() {
        driver.get(PAGE);
        WebElement footer = driver.findElement(By.tagName("footer"));
        int deltaY = footer.getRect().y;

        new Actions(driver)
                .scrollByAmount(0, deltaY)
                .perform();

        assertTrue(inViewport(footer));
    }

    private boolean inViewport(WebElement element) {
        String script =
                "for(var e=arguments[0],f=e.offsetTop,t=e.offsetLeft,o=e.offsetWidth,n=e.offsetHeight;"
                        + "e.offsetParent;)f+=(e=e.offsetParent).offsetTop,t+=e.offsetLeft;"
                        + "return f<window.pageYOffset+window.innerHeight&&t<window.pageXOffset+window.innerWidth&&f+n>"
                        + "window.pageYOffset&&t+o>window.pageXOffset";
        return (boolean) ((JavascriptExecutor) driver).executeScript(script, element);
    }
}

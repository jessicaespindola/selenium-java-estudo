package estudo.selenium.semana8;

import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;

public class ScreenshotOnFailure implements TestExecutionExceptionHandler, AfterEachCallback {

    @Override
    public void handleTestExecutionException(ExtensionContext context, Throwable throwable) throws Throwable {
        baseTest(context).saveFailureEvidence(context.getDisplayName());
        throw throwable;
    }

    @Override
    public void afterEach(ExtensionContext context) {
        baseTest(context).quitDriver();
    }

    private BaseTest baseTest(ExtensionContext context) {
        return (BaseTest) context.getRequiredTestInstance();
    }
}

package extensions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.events.WebDriverListener;

public class HighlightListener implements WebDriverListener {

    @Override
    public void beforeClick(WebElement element) {
        highlight(element);
    }

    @Override
    public void beforeSendKeys(WebElement element, CharSequence... keysToSend) {
        highlight(element);
    }

    private void highlight(WebElement element) {
        WebDriver driver = ((RemoteWebElement) element).getWrappedDriver();
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Делаю подсветку через setTimeout, чтобы Java-поток не ждал и тесты летали
        js.executeScript(
                "arguments[0].style.border='3px solid red'; " +
                        "var el = arguments[0]; " +
                        "setTimeout(function() { el.style.border=''; }, 200);",
                element
        );
    }
}
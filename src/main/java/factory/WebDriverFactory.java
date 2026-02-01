package factory;

import exceptions.BrowserNotSupportedException;
import factory.settings.ChromeSettings;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import extensions.HighlightListener;
import java.util.Locale;

public class WebDriverFactory {

    private final String browser = System.getProperty("browser.name", "chrome").toLowerCase(Locale.ROOT);

    public WebDriver create() {
        WebDriver original;
        switch (browser) {
                        case "chrome" -> {
                WebDriverManager.chromedriver().setup();
                original = new org.openqa.selenium.chrome.ChromeDriver((org.openqa.selenium.chrome.ChromeOptions) new ChromeSettings().settings());
            }
            default -> throw new BrowserNotSupportedException(browser);
        }
        return new EventFiringDecorator<>(new HighlightListener()).decorate(original);
    }
}
package extensions;

import com.google.inject.Guice;
import modules.PagesModule;
import org.junit.jupiter.api.extension.*;
import org.openqa.selenium.WebDriver;
import factory.WebDriverFactory;

public class UIExtension implements BeforeEachCallback, AfterEachCallback {

    private static final ExtensionContext.Namespace NAMESPACE = ExtensionContext.Namespace.create(UIExtension.class);

    @Override
    public void beforeEach(ExtensionContext context) {
        WebDriver driver = new WebDriverFactory().create();
        context.getStore(NAMESPACE).put("driver", driver);

        Guice.createInjector(new PagesModule(driver))
                .injectMembers(context.getRequiredTestInstance());
    }

    @Override
    public void afterEach(ExtensionContext context) {
        WebDriver driver = context.getStore(NAMESPACE).get("driver", WebDriver.class);
        if (driver != null) {
            driver.quit();
        }
    }
}
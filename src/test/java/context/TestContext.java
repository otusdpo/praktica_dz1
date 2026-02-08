package context;

import io.cucumber.guice.ScenarioScoped;
import org.openqa.selenium.WebDriver;
import pages.CatalogPage;
import pages.MainPage;

@ScenarioScoped
public class TestContext {
    public WebDriver driver;
    public MainPage mainPage;
    public CatalogPage catalogPage;
}
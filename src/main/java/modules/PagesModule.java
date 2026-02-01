package modules;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.openqa.selenium.WebDriver;
import pages.CatalogPage;
import pages.CoursePage;
import pages.MainPage;

public class PagesModule extends AbstractModule {
    private final WebDriver driver;
    public PagesModule(WebDriver driver) { this.driver = driver; }

    @Provides @Singleton public WebDriver getDriver() { return driver; }
    @Provides @Singleton public MainPage mainPage() { return new MainPage(driver); }
    @Provides @Singleton public CatalogPage catalogPage() { return new CatalogPage(driver); }
    @Provides @Singleton public CoursePage coursePage() { return new CoursePage(driver); }
}
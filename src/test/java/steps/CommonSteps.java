package steps;

import context.TestContext;
import factory.WebDriverFactory;
import io.cucumber.java.en.Given;
import pages.CatalogPage;
import pages.MainPage;
import com.google.inject.Inject;

public class CommonSteps {

    private final TestContext context;
    private final WebDriverFactory factory;

    @Inject
    public CommonSteps(TestContext context, WebDriverFactory factory) {
        this.context = context;
        this.factory = factory;
    }

    @Given("Я открываю браузер {string}")
    public void openBrowser(String browserName) {
        context.driver = factory.create(browserName);
    }

    @Given("Я открываю главную страницу")
    public void openMainPage() {
        context.mainPage = new MainPage(context.driver);
        context.mainPage.open();
    }

    @Given("Я открываю страницу каталога курсов")
    public void openCatalogPage() {
        context.catalogPage = new CatalogPage(context.driver);
        context.catalogPage.open();
    }
}
import org.citrusframework.TestCaseRunner;
import org.citrusframework.annotations.CitrusResource;
import org.citrusframework.annotations.CitrusTest;
import org.citrusframework.junit.jupiter.CitrusExtension;
import org.citrusframework.selenium.endpoint.SeleniumBrowser;
import org.citrusframework.selenium.endpoint.SeleniumBrowserConfiguration;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static org.citrusframework.actions.EchoAction.Builder.echo;
import static org.citrusframework.selenium.actions.SeleniumActionBuilder.selenium;

@ExtendWith(CitrusExtension.class)
public class CourseSearchCitrusTest {

    private final String SELENOID_URL = "http://localhost:4444/wd/hub";

    @Test
    @CitrusTest
    public void searchCourseOnDesktopTest(@CitrusResource TestCaseRunner runner) throws Exception {
        ChromeOptions options = new ChromeOptions();
        options.setCapability("selenoid:options", Map.of(
                "enableVNC", true,
                "enableVideo", false
        ));

        WebDriver driver = new RemoteWebDriver(new URL(SELENOID_URL), options);
        driver.manage().window().setSize(new Dimension(1920, 1080));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.ignoring(StaleElementReferenceException.class);

        SeleniumBrowserConfiguration config = new SeleniumBrowserConfiguration();
        config.setWebDriver(driver);
        SeleniumBrowser desktopBrowser = new SeleniumBrowser(config);

        try {
            runner.run(selenium().browser(desktopBrowser).start());

            runner.run(echo("Открываем каталог курсов Otus"));
            runner.run(selenium().browser(desktopBrowser).navigate("https://otus.ru/catalog/courses"));

            runner.run(echo("Ждем загрузки страницы (presenceOfElementLocated h1)..."));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h1")));

            runner.run(echo("Скроллим страницу в самый низ для подгрузки курсов..."));
            runner.run(selenium().browser(desktopBrowser).javascript("window.scrollTo(0, document.body.scrollHeight);"));

            runner.run(echo("Ждем ПРИСУТСТВИЯ карточек курсов в DOM..."));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(@href, '/lessons/')]")));

            runner.run(echo("Проверяем наличие любого курса по QA..."));
            By qaLocator = By.xpath("//a[contains(@href, '/lessons/') and contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'qa')]");
            wait.until(ExpectedConditions.presenceOfElementLocated(qaLocator));

            runner.run(echo("Тест десктопа пройден успешно!"));

        } finally {
            runner.run(selenium().browser(desktopBrowser).stop());
            if (driver != null) {
                driver.quit();
            }
        }
    }

    @Test
    @CitrusTest
    public void searchCourseOnMobileChromeTest(@CitrusResource TestCaseRunner runner) throws Exception {
        ChromeOptions options = new ChromeOptions();
        options.setCapability("selenoid:options", Map.of(
                "enableVNC", true,
                "enableVideo", false
        ));

        Map<String, String> mobileEmulation = new HashMap<>();
        mobileEmulation.put("deviceName", "Pixel 2");
        options.setExperimentalOption("mobileEmulation", mobileEmulation);

        WebDriver driver = new RemoteWebDriver(new URL(SELENOID_URL), options);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.ignoring(StaleElementReferenceException.class);

        SeleniumBrowserConfiguration config = new SeleniumBrowserConfiguration();
        config.setWebDriver(driver);
        SeleniumBrowser mobileBrowser = new SeleniumBrowser(config);

        try {
            runner.run(selenium().browser(mobileBrowser).start());

            runner.run(echo("Открываем мобильный каталог Otus"));
            runner.run(selenium().browser(mobileBrowser).navigate("https://otus.ru/catalog/courses"));

            runner.run(echo("Ожидание присутствия DOM..."));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h1")));

            runner.run(echo("Скроллим страницу..."));
            runner.run(selenium().browser(mobileBrowser).javascript("window.scrollTo(0, document.body.scrollHeight);"));

            runner.run(echo("Ожидание ПРИСУТСТВИЯ курсов в мобильной версии..."));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(@href, '/lessons/')]")));

            runner.run(echo("Успешный запуск в мобильной эмуляции!"));

        } finally {
            runner.run(selenium().browser(mobileBrowser).stop());
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
import org.citrusframework.TestCaseRunner;
import org.citrusframework.annotations.CitrusResource;
import org.citrusframework.annotations.CitrusTest;
import org.citrusframework.junit.jupiter.CitrusExtension;
import org.citrusframework.selenium.endpoint.SeleniumBrowser;
import org.citrusframework.selenium.endpoint.SeleniumBrowserConfiguration;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import server.MockServerSetup;

import java.net.URL;
import java.time.Duration;
import java.util.Map;

import static org.citrusframework.selenium.actions.SeleniumActionBuilder.selenium;
import static org.citrusframework.actions.EchoAction.Builder.echo;

@ExtendWith(CitrusExtension.class)
public class CourseSearchCitrusTest {

    private final String SELENOID_URL = "http://localhost:4444/wd/hub";
    // host.docker.internal позволяет Docker-контейнеру (Selenoid) достучаться до нашего локального WireMock
    private final String STUB_FRONTEND_URL = "http://host.docker.internal:8081/frontend";

    @BeforeAll
    public static void setUpServer() {
        // Поднимаем WireMock перед UI тестом
        MockServerSetup.startServer();
    }

    @AfterAll
    public static void tearDownServer() {
        // Гасим WireMock после тестов
        MockServerSetup.stopServer();
    }

    @Test
    @CitrusTest
    public void searchCourseOnStubFrontendTest(@CitrusResource TestCaseRunner runner) throws Exception {
        ChromeOptions options = new ChromeOptions();
        options.setCapability("selenoid:options", Map.of(
                "enableVNC", true,
                "enableVideo", false
        ));

        WebDriver driver = new RemoteWebDriver(new URL(SELENOID_URL), options);
        driver.manage().window().setSize(new Dimension(1920, 1080));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        SeleniumBrowserConfiguration config = new SeleniumBrowserConfiguration();
        config.setWebDriver(driver);
        SeleniumBrowser desktopBrowser = new SeleniumBrowser(config);

        try {
            runner.run(selenium().browser(desktopBrowser).start());

            runner.run(echo("Открываем наш Stub Frontend в Selenoid..."));
            runner.run(selenium().browser(desktopBrowser).navigate(STUB_FRONTEND_URL));

            runner.run(echo("Ждем, пока фронтенд запросит курсы по API и отрисует их..."));
            // Ждем появления списка <ul>
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("course-list")));

            runner.run(echo("Ищем курс 'QA java', который отдал наш WireMock..."));
            // Ждем появления элемента <li> с текстом курса из нашего стаба
            By qaCourseLocator = By.xpath("//li[contains(text(), 'QA java')]");
            wait.until(ExpectedConditions.presenceOfElementLocated(qaCourseLocator));

            runner.run(echo("UI-тест на Stub-сервере успешно пройден!"));

        } finally {
            runner.run(selenium().browser(desktopBrowser).stop());
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
package pages;

import annotations.Path;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

@Path("/catalog/courses")
public class CatalogPage extends AbsBasePage<CatalogPage> {

    public CatalogPage(WebDriver driver) {
        super(driver);
    }

    private final By courseCards = By.xpath("//a[contains(@href, '/lessons/')]");

    public List<String> getCoursesHtml() {
        return wait.ignoring(StaleElementReferenceException.class).until(d -> {
            return d.findElements(courseCards).stream()
                    .limit(10)
                    .map(e -> e.getAttribute("outerHTML"))
                    .collect(Collectors.toList());
        });
    }

    public CoursePage clickCourseByName(String name) {
        System.out.println("=== Ищем курс: [" + name + "] ===");

        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        try { Thread.sleep(1000); } catch (InterruptedException e) {}

        new WebDriverWait(driver, Duration.ofSeconds(15))
                .ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    List<WebElement> cards = d.findElements(courseCards);
                    for (WebElement card : cards) {
                        // Безопасно получаем текст
                        String text = card.getAttribute("textContent").replaceAll("\\s+", " ").trim();

                        if (text.toLowerCase().contains(name.toLowerCase())) {
                            System.out.println(">>> Нашел: " + text);
                            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", card);
                            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", card);
                            return true;
                        }
                    }
                    return false;
                });

        return new CoursePage(driver);
    }

    public String getPageHeader() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1"))).getText();
    }
}
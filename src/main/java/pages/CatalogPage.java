package pages;

import annotations.Path;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import java.util.stream.Collectors;

@Path("/catalog/courses")
public class CatalogPage extends AbsBasePage<CatalogPage> {

    public CatalogPage(WebDriver driver) {
        super(driver);
    }

    private final By courseCards = By.xpath("//div[count(a[contains(@href, '/lessons/')]) > 5]//a[contains(@href, '/lessons/')]");

    private final By courseTitle = By.xpath(".//h6 | .//div[contains(@class, 'title')]");

    public List<String> getCoursesHtml() {
        wait.until(ExpectedConditions.presenceOfElementLocated(courseCards));

        return driver.findElements(courseCards).stream()
                .limit(10)
                .map(e -> e.getAttribute("outerHTML"))
                .collect(Collectors.toList());
    }

    public CoursePage clickCourseByName(String name) {
        wait.until(d -> {
            d.findElements(courseCards).stream()
                    .filter(card -> {
                        List<WebElement> titles = card.findElements(courseTitle);
                        return !titles.isEmpty() && titles.get(0).getText().toLowerCase().contains(name.toLowerCase());
                    })
                    .findFirst()
                    .ifPresent(WebElement::click);
            return true;
        });
        return new CoursePage(driver);
    }

    public String getPageHeader() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1"))).getText();
    }
}
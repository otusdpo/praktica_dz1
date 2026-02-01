package pages;

import annotations.Path;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Path("/")
public class MainPage extends AbsBasePage<MainPage> {

    public MainPage(WebDriver driver) {
        super(driver);
    }

    private final By learningMenu = By.xpath("//*[contains(text(), 'Обучение')]");
    private final By catLinks = By.xpath("//a[contains(@href, '/categories/') or contains(@href, '/catalog/courses/')]");

    public MainPage hoverLearningMenu() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(learningMenu));

        actions.moveToElement(driver.findElement(learningMenu)).perform();

        return this;
    }

    public String clickRandomCategory() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(catLinks));

        List<WebElement> visibleLinks = driver.findElements(catLinks).stream()
                .filter(WebElement::isDisplayed)
                .collect(Collectors.toList());

        if (visibleLinks.isEmpty()) {
            throw new RuntimeException("Не найдено видимых категорий курсов в меню");
        }

        WebElement target = visibleLinks.get(new Random().nextInt(visibleLinks.size()));
        String categoryName = target.getText().trim();

        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", target);

        return categoryName;
    }
}
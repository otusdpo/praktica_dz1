package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CoursePage extends AbsBasePage<CoursePage> {

    public CoursePage(WebDriver driver) {
        super(driver);
    }

    public String getPageHeader() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")))
                .getText();
    }
}
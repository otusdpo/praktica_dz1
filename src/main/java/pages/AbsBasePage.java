package pages;

import commons.AbsCommon;
import annotations.Path;
import exceptions.PathNotFoundException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public abstract class AbsBasePage<T extends AbsBasePage<T>> extends AbsCommon {

    protected WebDriverWait wait;
    private final String baseUrl = System.getProperty("base.url", "https://otus.ru");

    public AbsBasePage(WebDriver driver) {

        super(driver);

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    private String getPath() {
        if (getClass().isAnnotationPresent(Path.class)) {
            return getClass().getAnnotation(Path.class).value();
        }
        throw new PathNotFoundException();
    }

    public T open() {
        driver.get(baseUrl + getPath());
        return (T) this;
    }
}
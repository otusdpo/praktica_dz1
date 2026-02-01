package commons;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;


public abstract class AbsCommon {

    protected WebDriver driver;

    protected Actions actions;


    public AbsCommon (WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
    }

}

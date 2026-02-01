package factory.settings;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.AbstractDriverOptions;

public class ChromeSettings implements ISettings {

    @Override
    public AbstractDriverOptions<?> settings() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments(
                "--start-maximized",
                "--disable-notifications",
                "--disable-infobars"
        );
        return options;
    }
}
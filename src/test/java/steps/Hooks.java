package steps;

import com.google.inject.Inject;
import context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

public class Hooks {
    private TestContext context;
    @Inject
    public Hooks(TestContext context) {
        this.context = context;
    }

    @After
    public void tearDown(Scenario scenario) {
        if (context.driver != null) {
            context.driver.quit();
        }
    }
}
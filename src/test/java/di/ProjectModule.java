package di;

import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import context.TestContext;
import factory.WebDriverFactory;

public class ProjectModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(TestContext.class).in(Scopes.SINGLETON);
        bind(WebDriverFactory.class).in(Scopes.SINGLETON);
    }
}
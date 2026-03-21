package extensions;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolutionException;
import org.junit.jupiter.api.extension.ParameterResolver;
import services.UserApi;

public class UserApiExtension implements ParameterResolver {

    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException {
        // Проверяем, что в параметры метода теста запрошен класс UserApi
        return parameterContext.getParameter().getType().equals(UserApi.class);
    }

    @Override
    public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException {
        // Создаем и возвращаем экземпляр, JUnit сам подставит его в тест (DI)
        return new UserApi();
    }
}
package config;

import java.io.InputStream;
import java.util.Properties;

public class ProjectConfig {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ProjectConfig.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                throw new RuntimeException("Файл конфигурации application.properties не найден в classpath");
            }
            properties.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при инициализации конфигурации", e);
        }
    }

    /**
     * Возвращает базовый URL приложения.
     * Приоритет отдается системной переменной 'baseUrl' (удобно для CI/CD).
     * Если переменная не задана, берется дефолтное значение из application.properties.
     */
    public static String getBaseUrl() {
        String defaultUrl = properties.getProperty("base.url");
        return System.getProperty("baseUrl", defaultUrl);
    }
}
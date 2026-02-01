package annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME) // Чтобы аннотация не пропадала при запуске тестов
@Target(ElementType.TYPE)
public @interface Path {
    String value();
}
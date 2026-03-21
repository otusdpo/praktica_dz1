package user;

import dto.User;
import extensions.UserApiExtension;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import services.UserApi;


@ExtendWith(UserApiExtension.class)
public class CreateUserPositiveTest {

    private ResponseSpecification responseSpec200;

    @BeforeEach
    public void setUp() {
        responseSpec200 = new ResponseSpecBuilder()
                .expectStatusCode(HttpStatus.SC_OK)
                .expectContentType(ContentType.JSON)
                .build();
    }

    /**
     * Проверяем успешное создание пользователя с последующей валидацией данных.
     */
    @Test
    public void testCreateUserSuccessAndValidateData(UserApi userApi) {

        User expectedUser = User.builder()
                .id(998877L)
                .username("positive_user_hw")
                .firstName("Ivan")
                .lastName("Ivanov")
                .email("ivan@test.com")
                .password("pass123")
                .phone("88005553535")
                .userStatus(1L)
                .build();

        userApi.createUser(expectedUser)
                .then()
                .spec(responseSpec200);

        User actualUser = userApi.getUser(expectedUser.getUsername())
                .then()
                .spec(responseSpec200)
                .extract()
                .as(User.class);

        Assertions.assertAll("Проверка данных созданного пользователя",
                () -> Assertions.assertEquals(expectedUser.getId(), actualUser.getId(), "ID не совпадает"),
                () -> Assertions.assertEquals(expectedUser.getUsername(), actualUser.getUsername(), "Username не совпадает"),
                () -> Assertions.assertEquals(expectedUser.getEmail(), actualUser.getEmail(), "Email не совпадает"),
                () -> Assertions.assertEquals(expectedUser.getFirstName(), actualUser.getFirstName(), "Имя не совпадает"),
                () -> Assertions.assertEquals(expectedUser.getLastName(), actualUser.getLastName(), "Фамилия не совпадает")
        );
    }
}
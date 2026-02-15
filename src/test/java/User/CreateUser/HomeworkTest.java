package User;

import dto.User;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import services.UserApi;

import static org.hamcrest.Matchers.equalTo;

public class HomeworkTest {

    private UserApi userApi;
    private ResponseSpecification responseSpec200;

    @BeforeEach
    public void setUp() {
        userApi = new UserApi();

        // Создаем ResponseSpecification для проверки успешных ответов (+2 балла)
        // Это позволяет переиспользовать проверки статуса и типа контента
        responseSpec200 = new ResponseSpecBuilder()
                .expectStatusCode(HttpStatus.SC_OK)
                .expectContentType(ContentType.JSON)
                .build();
    }

    // ==========================================
    // МЕТОД 1: POST /user (Создание пользователя)
    // ==========================================

    /**
     * Тест 1.1: Проверка успешного создания пользователя со всеми полями.
     * Что проверяем: При отправке полностью заполненного объекта User сервер возвращает статус 200,
     * а в теле ответа code=200.
     */
    @Test
    public void testCreateUserSuccess() {
        User user = User.builder()
                .id(101L)
                .username("testUserHW")
                .firstName("Test")
                .lastName("Homework")
                .email("test@hw.com")
                .password("12345")
                .phone("123456789")
                .userStatus(1L)
                .build();

        userApi.createUser(user)
                .then()
                .spec(responseSpec200) // Использование ResponseSpecification
                .body("code", equalTo(200))
                .body("type", equalTo("unknown"))
                .body("message", equalTo("101")); // API часто возвращает ID в поле message
    }

    /**
     * Тест 1.2: Проверка создания пользователя с минимальным набором данных.
     * Что проверяем: Сервер корректно обрабатывает запрос, содержащий только ID и username.
     */
    @Test
    public void testCreateUserWithMinimalData() {
        User user = User.builder()
                .id(102L)
                .username("minimalUser")
                .build();

        userApi.createUser(user)
                .then()
                .spec(responseSpec200)
                .body("message", equalTo("102"));
    }

    // ==========================================
    // МЕТОД 2: GET /user/{username} (Получение пользователя)
    // ==========================================

    /**
     * Тест 2.1: Получение существующего пользователя.
     * Что проверяем: Метод GET возвращает данные (ID и Email), совпадающие с предварительно созданным пользователем.
     */
    @Test
    public void testGetExistingUser() {
        // Шаг 1: Подготовка данных (создаем пользователя, чтобы было кого искать)
        String username = "searchUser";
        User user = User.builder()
                .id(555L)
                .username(username)
                .email("found@test.com")
                .build();

        userApi.createUser(user);

        // Шаг 2: Проверка метода GET
        userApi.getUser(username)
                .then()
                .spec(responseSpec200)
                .body("id", equalTo(555))
                .body("username", equalTo(username))
                .body("email", equalTo("found@test.com"));
    }

    /**
     * Тест 2.2: Попытка получить несуществующего пользователя.
     * Что проверяем: Если запросить пользователя, которого нет в базе, сервер должен вернуть статус 404
     * и сообщение "User not found".
     */
    @Test
    public void testGetNonExistentUser() {
        String nonExistentUsername = "imaginaryUser_XYZ_999";

        userApi.getUser(nonExistentUsername)
                .then()
                .statusCode(HttpStatus.SC_NOT_FOUND) // Ожидаем 404
                .body("message", equalTo("User not found"))
                .body("type", equalTo("error"));
    }
}
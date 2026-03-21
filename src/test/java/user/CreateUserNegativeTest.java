package user;

import extensions.UserApiExtension;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import services.UserApi;

import static org.hamcrest.Matchers.equalTo;

@ExtendWith(UserApiExtension.class)
public class CreateUserNegativeTest {

    /**
     * Проверяем обработку ошибки при запросе несуществующего пользователя.
     */
    @Test
    public void testGetNonExistentUser(UserApi userApi) {
        String nonExistentUsername = "unknown_user_123456789";

        userApi.getUser(nonExistentUsername)
                .then()
                .statusCode(HttpStatus.SC_NOT_FOUND)
                .body("message", equalTo("User not found"))
                .body("type", equalTo("error"));
    }
}
package User.сreateUser;

import dto.CreateUserResponseDTO;
import dto.UserDTO;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import services.PetStoreApi;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

public class CreateNewUserTest {

    private final PetStoreApi petStoreApi = new PetStoreApi();

    @Test
    void createNewUser() {

        UserDTO userDTO = UserDTO.builder()
                .id(400L)
                .userStatus(303L)
                .password("password")
                .phone("8-920-444-55-66")
                .build();

        petStoreApi.createUser(userDTO)
                .statusCode(HttpStatus.SC_OK)
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/CreateUser.json"))
                .time(lessThan(200L))
                .body("code", equalTo(200))
                .body("type", equalTo("unknown"))
                .body("message", equalTo("400"));

      /*  String actualMessage = petStoreApi.createUser(userDTO)
                .extract().jsonPath().get("message");
        String expectedMessage = "400";

        Assertions.assertEquals(expectedMessage, actualMessage, "Incorrect message value");

        CreateUserResponseDTO actualUser = petStoreApi.createUser(userDTO).extract().body().as(CreateUserResponseDTO.class);

        Long expectedCode = 200L;
        String expectedType = "unknown";

        Assertions.assertAll(
                () -> Assertions.assertEquals(expectedCode, actualUser.getCode(), "Incorrect code"),
                () -> Assertions.assertEquals(expectedType, actualUser.getType(), "Incorrect type"),
                () -> Assertions.assertEquals(String.valueOf(userDTO.getId()), actualUser.getMessage(), "Incorrect code")
        );*/
    }

    @Test
    void createUserTwice() {
        UserDTO userDTO = UserDTO.builder()
                .id(400L)
                .userStatus(303L)
                .password("password")
                .phone("8-920-444-55-66")
                .build();

        petStoreApi.createUser(userDTO)
                .statusCode(HttpStatus.SC_OK);

        petStoreApi.createUser(userDTO)
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .body("errorMessage", equalTo("User already exist"));
    }
}

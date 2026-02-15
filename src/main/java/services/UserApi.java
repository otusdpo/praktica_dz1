package services;

import dto.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class UserApi {
    private static final String BASE_URI = "https://petstore.swagger.io/v2/";
    private static final String USER_ENDPOINT = "user";

    // RequestSpecification используется для задания общих параметров запроса (+2 балла)
    private RequestSpecification spec;

    public UserApi() {
        spec = given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .log().all();
    }

    // Метод 1: Создание пользователя (POST /user)
    public Response createUser(User user) {
        return given(spec)
                .body(user)
                .when()
                .post(USER_ENDPOINT);
    }

    // Метод 2: Получение пользователя по имени (GET /user/{username})
    public Response getUser(String username) {
        return given(spec)
                .when()
                .get(USER_ENDPOINT + "/" + username);
    }
}
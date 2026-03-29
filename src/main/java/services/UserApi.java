package services;

import config.ProjectConfig;
import dto.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class UserApi {
    private static final String BASE_URL = System.getProperty("base.url", "https://petstore.swagger.io/v2");
    private RequestSpecification spec;

    public UserApi() {
        spec = given()
                .baseUri(ProjectConfig.getBaseUrl())
                .contentType(ContentType.JSON)
                .log().all();
    }

    public Response createUser(User user) {
        return given(spec)
                .body(user)
                .when()
                .post(USER_ENDPOINT);
    }

    public Response getUser(String username) {
        return given(spec)
                .when()
                .get(USER_ENDPOINT + "/" + username);
    }
}
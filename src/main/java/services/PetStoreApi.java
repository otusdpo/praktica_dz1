package services;

import dto.UserDTO;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class PetStoreApi {
    private static final String BASE_URL = "https://petstore.swagger.io/v2";
    private static final String USER= "/user";
    private RequestSpecification spec;

    public PetStoreApi(){
        spec =   given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .log().all();
    }


    public ValidatableResponse createUser(UserDTO userDTO) {

      return   given(spec)
                .basePath(USER)
                .body(userDTO)
        .when()
                .post()
        .then()
                .log().all();
    }
}

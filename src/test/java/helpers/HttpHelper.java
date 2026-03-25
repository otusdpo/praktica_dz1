package helpers;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class HttpHelper {

    // Метод делает GET запрос и сразу проверяет, что ответ соответствует JSON-схеме
    public static Response getAndValidateSchema(String baseUrl, String endpoint, String schemaPath) {
        return RestAssured.given()
                .baseUri(baseUrl)
                .when()
                .get(endpoint)
                .then()
                .statusCode(200)
                // Магия RestAssured: валидация схемы в одну строчку!
                .body(matchesJsonSchemaInClasspath(schemaPath))
                .extract().response();
    }
}
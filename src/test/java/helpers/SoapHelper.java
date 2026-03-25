package helpers;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class SoapHelper {

    // Метод делает POST запрос с отправкой SOAP (XML) тела
    public static Response sendSoapRequest(String endpoint, String soapBody) {
        return RestAssured.given()
                .header("Content-Type", "text/xml; charset=utf-8")
                .body(soapBody)
                .when()
                .post(endpoint)
                .then()
                .statusCode(200) // Успешный SOAP ответ всегда 200
                .extract().response();
    }
}
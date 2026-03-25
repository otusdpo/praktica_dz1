package steps;

import helpers.HttpHelper;
import helpers.SoapHelper;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import server.MockServerSetup;

public class ApiSteps {

    private Response response;
    private final String BASE_URL = "http://localhost:8081";

    @Given("WireMock server is running on port {int}")
    public void wireMockServerIsRunning(int port) {
        // Поднимаем наш Stub-сервер перед тестами
        MockServerSetup.startServer();
    }

    @When("I send GET request to {string} and validate against {string}")
    public void iSendGetRequestAndValidateSchema(String endpoint, String schemaPath) {
        // Используем наш HttpHelper!
        response = HttpHelper.getAndValidateSchema(BASE_URL, endpoint, schemaPath);
    }

    @Then("the response status should be {int}")
    public void theResponseStatusShouldBe(int expectedStatusCode) {
        Assertions.assertEquals(expectedStatusCode, response.statusCode(), "Неверный статус код!");
    }

    @When("I send a SOAP request to {string} with body:")
    public void iSendSoapRequestWithBody(String endpoint, String soapBody) {
        // Используем наш SoapHelper!
        response = SoapHelper.sendSoapRequest(endpoint, soapBody);
    }

    @Then("the SOAP response should contain {string}")
    public void theSoapResponseShouldContain(String expectedText) {
        Assertions.assertTrue(response.asString().contains(expectedText), "Ответ не содержит ожидаемый текст!");
    }
}
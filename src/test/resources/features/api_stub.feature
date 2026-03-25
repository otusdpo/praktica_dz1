Feature: API Stub Testing and Helpers Validation

  Background:
    Given WireMock server is running on port 8081

  Scenario: Получение списка курсов и валидация схемы
    When I send GET request to "/cource/get/all" and validate against "schemas/course_schema.json"
    Then the response status should be 200

  Scenario: Получение всех пользователей и валидация схемы
    When I send GET request to "/user/get/all" and validate against "schemas/user_schema.json"
    Then the response status should be 200

  Scenario: Получение оценки пользователя и валидация схемы
    When I send GET request to "/user/get/123" and validate against "schemas/score_schema.json"
    Then the response status should be 200

  Scenario: Тестирование SOAP-хелпера на публичном сервисе
    # Стучимся в бесплатный публичный SOAP веб-сервис для проверки хелпера
    When I send a SOAP request to "http://www.dneonline.com/calculator.asmx" with body:
      """
      <?xml version="1.0" encoding="utf-8"?>
      <soap:Envelope xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
        <soap:Body>
          <Add xmlns="http://tempuri.org/">
            <intA>5</intA>
            <intB>5</intB>
          </Add>
        </soap:Body>
      </soap:Envelope>
      """
    Then the SOAP response should contain "10"
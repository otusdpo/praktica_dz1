package server;

import com.github.tomakehurst.wiremock.WireMockServer;
import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class MockServerSetup {

    private static WireMockServer wireMockServer;

    public static void startServer() {
        if (wireMockServer == null) {
            // Поднимаем сервер на порту 8081
            wireMockServer = new WireMockServer(8081);
            wireMockServer.start();
            configureFor("localhost", 8081);

            System.out.println("WireMock Server запущен на http://localhost:8081");
            setupStubs();
        }
    }

    public static void stopServer() {
        if (wireMockServer != null) {
            wireMockServer.stop();
            wireMockServer = null;
        }
    }

    private static void setupStubs() {
        // 1. Метод: Оценка пользователя /user/get/{id}
        stubFor(get(urlPathMatching("/user/get/[0-9]+"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(200)
                        .withBody("{\n" +
                                "  \"name\": \"Test user\",\n" +
                                "  \"score\": 78\n" +
                                "}")));

        // 2. Метод: Список курсов /cource/get/all
        stubFor(get(urlEqualTo("/cource/get/all"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(200)
                        .withBody("[\n" +
                                "  {\n" +
                                "    \"name\": \"QA java\",\n" +
                                "    \"price\": 15000\n" +
                                "  },\n" +
                                "  {\n" +
                                "    \"name\": \"Java\",\n" +
                                "    \"price\": 12000\n" +
                                "  }\n" +
                                "]")));

        // 3. Метод: Все пользователи /user/get/all
        stubFor(get(urlEqualTo("/user/get/all"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(200)
                        .withBody("{\n" +
                                "  \"name\": \"Test user\",\n" +
                                "  \"cource\": \"QA\",\n" +
                                "  \"email\": \"test@test.test\",\n" +
                                "  \"age\": 23\n" +
                                "}")));

        // 4. БОНУС: Stub Frontend (HTML страничка для Selenoid)
        String htmlFrontend = "<html><head><title>Stub Frontend</title></head>" +
                "<body><h1>Курсы Otus</h1><ul id='course-list'></ul>" +
                "<script>" +
                "fetch('/cource/get/all').then(res => res.json()).then(data => {" +
                "  data.forEach(c => document.getElementById('course-list').innerHTML += '<li>' + c.name + ' - ' + c.price + '</li>');" +
                "});" +
                "</script></body></html>";

        stubFor(get(urlEqualTo("/frontend"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "text/html; charset=UTF-8")
                        .withStatus(200)
                        .withBody(htmlFrontend)));
    }
}
package apiutils;

import java.util.HashMap;
import java.util.Map;

import io.restassured.response.Response;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;

public class TokenManager {

    private static String token;

    // ✅ Get token
    public static String getToken() {
        if (token == null) {
            token = generateToken();
        }
        return token;
    }

    // ✅ Common headers
    public static Map<String, String> getAuthHeaders() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer " + getToken());
        headers.put("Content-Type", "application/json");
        return headers;
    }

    // 🔐 Generate token
    private static String generateToken() {

        String baseUrl = ConfigReader.getAPI("baseUrl");
        String endpoint = ConfigReader.getAPI("login.endpoint");
        String username = ConfigReader.getAPI("api.username");
        String password = ConfigReader.getAPI("api.password");

        // ✅ Correct payload (NO login wrapper)
        Map<String, Object> body = new HashMap<>();
        body.put("username", username);
        body.put("password", password);
        body.put("device_info", "Chrome");

        System.out.println("Base URL: " + baseUrl);
        System.out.println("Endpoint: " + endpoint);
        System.out.println("Request Body: " + body);

        Response response =
                given()
                        .baseUri(baseUrl)
                        .header("Content-Type", "application/json")
                        .body(body)
                        .log().all()
                .when()
                        .post(endpoint)
                .then()
                        .log().all()
                        .extract()
                        .response();

        System.out.println("Login Status Code: " + response.getStatusCode());
        response.prettyPrint();

        if (response.getStatusCode() != 200) {
            throw new RuntimeException("Login Failed → " + response.asString());
        }

        // ✅ Flexible token extraction
        String token = response.jsonPath().getString("token");

        if (token == null) {
            token = response.jsonPath().getString("access_token");
        }

        if (token == null) {
            token = response.jsonPath().getString("data.token");
        }

        if (token == null) {
            throw new RuntimeException("Token not found in response");
        }

        System.out.println("Token Generated: " + token);

        return token;
    }
}
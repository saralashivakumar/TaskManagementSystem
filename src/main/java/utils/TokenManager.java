package utils;

import java.util.HashMap;
import java.util.Map;
import io.restassured.response.Response;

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

    // ✅ Headers
    public static Map<String, String> getAuthHeaders() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer " + getToken());
        headers.put("Content-Type", "application/json");
        return headers;
    }

    // 🔐 Generate token
    private static String generateToken() {

        Response response =
                given()
                        .baseUri("http://172.21.0.77:1333")
                        .header("Content-Type", "application/json")
                        .body("{\"email\":\"admin@gmail.com\",\"password\":\"Admin@123\"}")
                        .post("/api/auth/login"); // 🔴 CHANGE THIS IF WRONG

        System.out.println("Login Status Code: " + response.getStatusCode());	
        System.out.println("Login Response: " + response.asPrettyString());

        // ❌ If API fails
        if (response.getStatusCode() != 200) {
            throw new RuntimeException("Login Failed → " + response.asString());
        }

        // ✅ Extract token (handle multiple formats)
        if (response.getContentType().contains("application/json")) {

            // try normal
            String token = response.jsonPath().getString("token");

            if (token == null) {
                token = response.jsonPath().getString("data.token");
            }

            if (token == null) {
                throw new RuntimeException("Token not found in response");
            }

            return token;
        } else {
            throw new RuntimeException("Invalid response: " + response.asString());
        }
    }
}
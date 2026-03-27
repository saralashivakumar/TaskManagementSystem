package api;

import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.*;

public class ApiClient {

    static {
        baseURI = "https://tmsbackend.brihaspathi.com"; // ✅ FIXED
    }

    // ✅ GET
    public static Response get(String endpoint) {
        return given()
                .when()
                .get(endpoint);
    }

    // ✅ GET with headers
    public static Response get(String endpoint, Map<String, String> headers) {
        return given()
                .headers(headers)
                .when()
                .get(endpoint);
    }

    // ✅ POST
    public static Response post(String endpoint, Object body) {
        return given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(endpoint);
    }

    // ✅ POST with headers
    public static Response post(String endpoint, Object body, Map<String, String> headers) {
        return given()
                .headers(headers)
                .body(body)
                .when()
                .post(endpoint);
    }

    // ✅ PUT
    public static Response put(String endpoint, Object body) {
        return given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .put(endpoint);
    }

    // ✅ PATCH
    public static Response patch(String endpoint, Object body) {
        return given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .patch(endpoint);
    }

    // ✅ DELETE
    public static Response delete(String endpoint) {
        return given()
                .when()
                .delete(endpoint);
    }

    // ✅ DELETE with headers
    public static Response delete(String endpoint, Map<String, String> headers) {
        return given()
                .headers(headers)
                .when()
                .delete(endpoint);
    }
}
package api;

import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.*;

public class ApiClient {

    static {
        baseURI = "http://172.21.0.77:1333"; // ✅ ADD THIS
    }

    public static Response get(String endpoint) {
        return given()
                .when()
                .get(endpoint);
    }

    public static Response get(String endpoint, Map<String, String> headers) {
        return given()
                .headers(headers)
                .when()
                .get(endpoint);
    }

    public static Response post(String endpoint, Object body) {
        return given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(endpoint);
    }

    public static Response post(String endpoint, Object body, Map<String, String> headers) {
        return given()
                .headers(headers)
                .body(body)
                .when()
                .post(endpoint);
    }

    public static Response put(String endpoint, Object body) {
        return given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .put(endpoint);
    }

    public static Response patch(String endpoint, Object body) {
        return given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .patch(endpoint);
    }

    public static Response delete(String endpoint) {
        return given()
                .when()
                .delete(endpoint);
    }

    public static Response delete(String endpoint, Map<String, String> headers) {
        return given()
                .headers(headers)
                .when()
                .delete(endpoint);
    }
}
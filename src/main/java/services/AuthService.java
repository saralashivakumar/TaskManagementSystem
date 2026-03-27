package services;

import static io.restassured.RestAssured.given;

import apiutils.TokenManager;
import io.restassured.response.Response;
import utils.ConfigReader;

public class AuthService {

    private String baseUrl = ConfigReader.getAPI("baseUrl");

    // ✅ GET ME (No body)
    public Response getMe() {
        return given()
                .baseUri(baseUrl)
                .headers(TokenManager.getAuthHeaders())
        .when()
                .get("/api/auth/me");
    }

    // ✅ LOGOUT (No body)
    public Response logout() {
        return given()
                .baseUri(baseUrl)
                .headers(TokenManager.getAuthHeaders())
        .when()
                .post("/api/auth/logout");
    }

    // ✅ VERIFY OLD PASSWORD
    public Response verifyOldPassword(String oldPassword) {
        return given()
                .baseUri(baseUrl)
                .headers(TokenManager.getAuthHeaders())
                .body("{\"old_password\":\"" + oldPassword + "\"}")
        .when()
                .post("/api/auth/verify-old-password");
    }

    // ✅ CHANGE PASSWORD
    public Response changePassword(String oldPass, String newPass) {
        return given()
                .baseUri(baseUrl)
                .headers(TokenManager.getAuthHeaders())
                .body("{\"old_password\":\"" + oldPass + "\",\"new_password\":\"" + newPass + "\"}")
        .when()
                .post("/api/auth/change-password");
    }

    // ✅ FORGOT PASSWORD (No token required)
    public Response forgotPassword(String email) {
        return given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .body("{\"email\":\"" + email + "\"}")
        .when()
                .post("/api/auth/forgot-password");
    }
}
package services;

import static io.restassured.RestAssured.given;
import services.AuthService;
import apiutils.TokenManager;
import io.restassured.response.Response;
import reporting.ExtentTestManager;
import utils.ConfigReader;

public class AuthService {

    private String baseUrl = ConfigReader.getAPI("baseUrl");

    // ✅ GET ME
    public Response getMe() {

        String endpoint = "/api/auth/me";
        String url = baseUrl + endpoint;

        // 🔥 LOG FULL URL
        ExtentTestManager.getTest().info("🌐 API URL: " + url);

        return given()
                .baseUri(baseUrl)
                .headers(TokenManager.getAuthHeaders())
        .when()
                .get(endpoint);
    }

    // ✅ LOGOUT
    public Response logout() {

        String endpoint = "/api/auth/logout";
        String url = baseUrl + endpoint;

        ExtentTestManager.getTest().info("🌐 API URL: " + url);

        return given()
                .baseUri(baseUrl)
                .headers(TokenManager.getAuthHeaders())
        .when()
                .post(endpoint);
    }

    // ✅ VERIFY OLD PASSWORD
    public Response verifyOldPassword(String oldPassword) {

        String endpoint = "/api/auth/verify-old-password";
        String url = baseUrl + endpoint;

        ExtentTestManager.getTest().info("🌐 API URL: " + url);

        return given()
                .baseUri(baseUrl)
                .headers(TokenManager.getAuthHeaders())
                .body("{\"old_password\":\"" + oldPassword + "\"}")
        .when()
                .post(endpoint);
    }

    // ✅ CHANGE PASSWORD
    public Response changePassword(String oldPass, String newPass) {

        String endpoint = "/api/auth/change-password";
        String url = baseUrl + endpoint;

        ExtentTestManager.getTest().info("🌐 API URL: " + url);

        return given()
                .baseUri(baseUrl)
                .headers(TokenManager.getAuthHeaders())
                .body("{\"old_password\":\"" + oldPass + "\",\"new_password\":\"" + newPass + "\"}")
        .when()
                .post(endpoint);
    }

    // ✅ FORGOT PASSWORD
    public Response forgotPassword(String email) {

        String endpoint = "/api/auth/forgot-password";
        String url = baseUrl + endpoint;

        ExtentTestManager.getTest().info("🌐 API URL: " + url);

        return given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .body("{\"email\":\"" + email + "\"}")
        .when()
                .post(endpoint);
    }
}
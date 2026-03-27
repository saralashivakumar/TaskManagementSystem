package services;

import io.restassured.response.Response;
import api.ApiClient;
import constants.Endpoints;
import apiutils.TokenManager;

import java.util.Map;

public class UserService {

    // 🔹 Create User API (WITH TOKEN)
    public static Response createUser(Map<String, Object> payload) {
        return ApiClient.post(Endpoints.CREATE_USER, payload, TokenManager.getAuthHeaders());
    }

    // 🔹 Get Users API (WITH TOKEN)
    public static Response getUsers() {
        return ApiClient.get(Endpoints.GET_USERS, TokenManager.getAuthHeaders());
    }
}
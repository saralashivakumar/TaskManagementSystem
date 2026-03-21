package services;

import api.ApiClient;
import constants.Endpoints;
import io.restassured.response.Response;

public class AuthService {

    public Response login(String payload) {
        return ApiClient.post(Endpoints.LOGIN, payload);
    }
}
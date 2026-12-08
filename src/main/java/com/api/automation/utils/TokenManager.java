
package com.api.automation.utils;

import com.api.automation.api.AuthAPI;
import com.api.automation.config.ConfigReader;
import com.api.automation.models.request.AuthRequest;

import io.restassured.response.Response;

public class TokenManager {

    private static String token;

    public static String getToken() {

        if (token == null || token.isEmpty()) {

            AuthRequest authRequest = new AuthRequest(
                    ConfigReader.getProperty("username"),
                    ConfigReader.getProperty("password")
            );

            AuthAPI authAPI = new AuthAPI();

            Response response = authAPI.createToken(authRequest);

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Token generation failed: " + response.asString()
                );
            }

            token = response.jsonPath().getString("token");
        }

        return token;
    }

    public static void clearToken() {
        token = null;
    }
}

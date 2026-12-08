
package com.api.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.automation.api.AuthAPI;
import com.api.automation.base.BaseTest;
import com.api.automation.config.ConfigReader;
import com.api.automation.models.request.AuthRequest;
import com.api.automation.models.response.AuthResponse;

import io.restassured.response.Response;

public class AuthTest extends BaseTest {

    @Test
    public void validLoginTest() {

        // Create login request
        AuthRequest authRequest = new AuthRequest(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        // Call Authentication API
        AuthAPI authAPI = new AuthAPI();

        Response response = authAPI.createToken(authRequest);

        // Validate status code
        Assert.assertEquals(response.statusCode(), 200);

        // Convert JSON response into Java object
        AuthResponse authResponse = response.as(AuthResponse.class);

        // Validate generated token
        Assert.assertNotNull(authResponse.getToken());

        Assert.assertFalse(authResponse.getToken().isEmpty());
    }
}

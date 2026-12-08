

package com.api.automation.api;

import static io.restassured.RestAssured.given;

import com.api.automation.constants.Endpoints;
import com.api.automation.specs.RequestSpecFactory;
import com.api.automation.models.request.AuthRequest;
import com.api.automation.utils.LoggerUtility;

import io.restassured.response.Response;

public class AuthAPI {

    public Response createToken(AuthRequest authRequest) {

        LoggerUtility.info("Sending Create Token API request");

        Response response = given()
                .spec(RequestSpecFactory.getRequestSpec())
                .body(authRequest)
                .when()
                .post(Endpoints.AUTH);

        LoggerUtility.info("Create Token API Status Code: "
                + response.getStatusCode());

        return response;
    }
}

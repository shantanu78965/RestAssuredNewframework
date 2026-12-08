package com.api.automation.tests;
import com.api.automation.config.ConfigReader;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class FirstAPITest {

    @Test
    public void getBookingIdsTest() {

        given()
            .baseUri(".baseUri(ConfigReader.getProperty(\"baseUrl\"))")

        .when()
            .get("/booking")

        .then()
            .statusCode(200);
    }
}
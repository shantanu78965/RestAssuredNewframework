package com.api.automation.specs;

import com.api.automation.config.ConfigReader;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import io.restassured.http.ContentType;

public class RequestSpecFactory {

    public static RequestSpecification getRequestSpec() {

        return new RequestSpecBuilder()

                .setBaseUri(ConfigReader.getProperty("baseUrl"))

                .setContentType(ContentType.JSON)

                .setAccept("application/json")

                .build();
    }
}




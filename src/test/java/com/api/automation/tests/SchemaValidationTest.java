
package com.api.automation.tests;

import org.testng.annotations.Test;

import com.api.automation.api.BookingAPI;
import com.api.automation.base.BaseTest;
import com.api.automation.utils.TestDataFactory;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import io.restassured.response.Response;

public class SchemaValidationTest extends BaseTest {

    @Test
    public void bookingSchemaValidationTest() {

        BookingAPI bookingAPI = new BookingAPI();

        Response response = bookingAPI.createBooking(
                TestDataFactory.createBookingData()
        );

        response.then()
                .statusCode(200)
                .body(
                    matchesJsonSchemaInClasspath(
                        "schemas/booking-schema.json"
                    )
                );
    }
}

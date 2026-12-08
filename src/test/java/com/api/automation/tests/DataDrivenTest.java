
package com.api.automation.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.api.automation.api.BookingAPI;
import com.api.automation.base.BaseTest;
import com.api.automation.models.request.BookingRequest;
import com.api.automation.utils.JsonUtils;

import io.restassured.response.Response;

public class DataDrivenTest extends BaseTest {

    @DataProvider(name = "bookingData")
    public Object[][] bookingDataProvider() {

        // Read JSON file and convert into Java array
        BookingRequest[] bookings =
                JsonUtils.readJsonFile(
                    "src/test/resources/testdata/booking-data.json",
                    BookingRequest[].class
                );

        // Convert Java array into TestNG DataProvider format
        Object[][] testData = new Object[bookings.length][1];

        for (int i = 0; i < bookings.length; i++) {
            testData[i][0] = bookings[i];
        }

        return testData;
    }

    @Test(dataProvider = "bookingData")
    public void createBookingWithJsonDataTest(
            BookingRequest bookingRequest) {

        BookingAPI bookingAPI = new BookingAPI();

        Response response =
                bookingAPI.createBooking(bookingRequest);

        Assert.assertEquals(response.statusCode(), 200);

        Assert.assertTrue(
                response.jsonPath().getInt("bookingid") > 0
        );

        Assert.assertEquals(
                response.jsonPath().getString("booking.firstname"),
                bookingRequest.getFirstname()
        );
    }
}

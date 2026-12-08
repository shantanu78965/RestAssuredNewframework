
package com.api.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.automation.api.BookingAPI;
import com.api.automation.base.BaseTest;
import com.api.automation.models.request.BookingRequest;
import com.api.automation.models.response.BookingResponse;
import com.api.automation.utils.TestDataFactory;

import io.restassured.response.Response;

public class BookingTest extends BaseTest {

    @Test
    public void createBookingTest() {

        // Prepare booking test data
        BookingRequest bookingRequest =
                TestDataFactory.createBookingData();

        // Create API object
        BookingAPI bookingAPI = new BookingAPI();

        // Call Create Booking API
        Response response =
                bookingAPI.createBooking(bookingRequest);

        // Validate status code
        Assert.assertEquals(response.statusCode(), 200);

        // Deserialize response into Java object
        BookingResponse bookingResponse =
                response.as(BookingResponse.class);

        // Validate booking ID
        Assert.assertTrue(bookingResponse.getBookingid() > 0);

        // Validate booking details
        Assert.assertEquals(
                bookingResponse.getBooking().getFirstname(),
                bookingRequest.getFirstname()
        );

        Assert.assertEquals(
                bookingResponse.getBooking().getLastname(),
                bookingRequest.getLastname()
        );
    }

    @Test
    public void getAllBookingIdsTest() {

        BookingAPI bookingAPI = new BookingAPI();

        Response response = bookingAPI.getBookingIds();

        Assert.assertEquals(response.statusCode(), 200);

        Assert.assertTrue(response.jsonPath().getList("$").size() >= 0);
    }
}

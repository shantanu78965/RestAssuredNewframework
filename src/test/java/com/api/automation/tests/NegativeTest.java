
package com.api.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.automation.api.BookingAPI;
import com.api.automation.base.BaseTest;

import io.restassured.response.Response;

public class NegativeTest extends BaseTest {

    @Test
    public void invalidBookingIdTest() {

        BookingAPI bookingAPI = new BookingAPI();

        Response response = bookingAPI.getBooking(-999999);

        Assert.assertEquals(response.statusCode(), 404);
    }

    @Test
    public void invalidAuthenticationTokenTest() {

        BookingAPI bookingAPI = new BookingAPI();

        Response response = bookingAPI.deleteBooking(
                1, "invalid_token_123"
        );

        Assert.assertEquals(response.statusCode(), 403);
    }
}

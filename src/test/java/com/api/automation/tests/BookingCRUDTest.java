
package com.api.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.automation.api.BookingAPI;
import com.api.automation.base.BaseTest;
import com.api.automation.models.request.BookingRequest;
import com.api.automation.utils.TestDataFactory;
import com.api.automation.utils.TokenManager;

import io.restassured.response.Response;

public class BookingCRUDTest extends BaseTest {

    @Test
    public void completeBookingLifecycleTest() {

        BookingAPI bookingAPI = new BookingAPI();

        // 1. Generate Authentication Token
        String token = TokenManager.getToken();

        Assert.assertNotNull(token);

        // 2. Create Booking
        BookingRequest bookingData =
                TestDataFactory.createBookingData();

        Response createResponse =
                bookingAPI.createBooking(bookingData);

        Assert.assertEquals(createResponse.statusCode(), 200);

        int bookingId =
                createResponse.jsonPath().getInt("bookingid");

        Assert.assertTrue(bookingId > 0);

        // 3. Get Booking
        Response getResponse =
                bookingAPI.getBooking(bookingId);

        Assert.assertEquals(getResponse.statusCode(), 200);

        // 4. Update Booking - PUT
        BookingRequest updatedData =
                TestDataFactory.createUpdatedBookingData();

        Response putResponse =
                bookingAPI.updateBooking(
                        bookingId, token, updatedData);

        Assert.assertEquals(putResponse.statusCode(), 200);

        // 5. Partial Update - PATCH
        Response patchResponse =
                bookingAPI.partialUpdateBooking(
                        bookingId, token, updatedData);

        Assert.assertEquals(patchResponse.statusCode(), 200);

        // 6. Delete Booking
        Response deleteResponse =
                bookingAPI.deleteBooking(bookingId, token);

        Assert.assertEquals(deleteResponse.statusCode(), 201);

        // 7. Verify Deletion
        Response verifyResponse =
                bookingAPI.getBooking(bookingId);

        Assert.assertEquals(verifyResponse.statusCode(), 404);
    }
}

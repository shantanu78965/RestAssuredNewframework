

package com.api.automation.api;

import static io.restassured.RestAssured.given;

import com.api.automation.constants.Endpoints;
import com.api.automation.models.request.BookingRequest;
import com.api.automation.specs.RequestSpecFactory;
import com.api.automation.utils.LoggerUtility;

import io.restassured.response.Response;

public class BookingAPI {

    // Get all booking IDs
    public Response getBookingIds() {

        LoggerUtility.info("Getting all booking IDs");

        Response response = given()
                .spec(RequestSpecFactory.getRequestSpec())
                .when()
                .get(Endpoints.BOOKING);

        LoggerUtility.info("Get Booking IDs Status: "
                + response.getStatusCode());

        return response;
    }

    // Create booking
    public Response createBooking(BookingRequest bookingRequest) {

        LoggerUtility.info("Creating new booking");

        Response response = given()
                .spec(RequestSpecFactory.getRequestSpec())
                .body(bookingRequest)
                .log().all()
                .when()
                .post(Endpoints.BOOKING);
        LoggerUtility.info("Create Booking Response Body: "
                + response.asPrettyString());

        LoggerUtility.info("Create Booking Status: "
                + response.getStatusCode());

        return response;
    }

    // Get booking by ID
    public Response getBooking(int bookingId) {

        LoggerUtility.info("Getting booking ID: " + bookingId);

        Response response = given()
                .spec(RequestSpecFactory.getRequestSpec())
                .pathParam("id", bookingId)
                .when()
                .get(Endpoints.BOOKING_BY_ID);

        LoggerUtility.info("Get Booking Status: "
                + response.getStatusCode());

        return response;
    }

    // Update complete booking
    public Response updateBooking(
            int bookingId,
            String token,
            BookingRequest bookingRequest) {

        LoggerUtility.info("Updating booking ID: " + bookingId);

        Response response = given()
                .spec(RequestSpecFactory.getRequestSpec())
                .cookie("token", token)
                .pathParam("id", bookingId)
                .body(bookingRequest)
                .when()
                .put(Endpoints.BOOKING_BY_ID);

        LoggerUtility.info("Update Booking Status: "
                + response.getStatusCode());

        return response;
    }

    // Partial update booking
    public Response partialUpdateBooking(
            int bookingId,
            String token,
            BookingRequest bookingRequest) {

        LoggerUtility.info("Partially updating booking ID: " + bookingId);

        Response response = given()
                .spec(RequestSpecFactory.getRequestSpec())
                .cookie("token", token)
                .pathParam("id", bookingId)
                .body(bookingRequest)
                .when()
                .patch(Endpoints.BOOKING_BY_ID);

        LoggerUtility.info("Partial Update Status: "
                + response.getStatusCode());

        return response;
    }

    // Delete booking
    public Response deleteBooking(int bookingId, String token) {

        LoggerUtility.info("Deleting booking ID: " + bookingId);

        Response response = given()
                .spec(RequestSpecFactory.getRequestSpec())
                .cookie("token", token)
                .pathParam("id", bookingId)
                .when()
                .delete(Endpoints.BOOKING_BY_ID);

        LoggerUtility.info("Delete Booking Status: "
                + response.getStatusCode());

        return response;
    }
}

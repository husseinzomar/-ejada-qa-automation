package com.hussein.qa.api;

import org.junit.jupiter.api.Test;

import com.hussein.qa.config.ConfigReader;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.equalTo;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class OrdersApiTest {

    private final ConfigReader config = new ConfigReader();

    private String generateAccessToken() {

        String email = "qa-" + UUID.randomUUID() + "@example.com";

        String requestBody = """
                {
                    "clientName": "QA Automation",
                    "clientEmail": "%s"
                }
                """.formatted(email);

        Response response = given()
                .baseUri(config.getApiBaseUrl())
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/api-clients");

        response.then()
                .statusCode(201)
                .body("accessToken", notNullValue());

        return response.jsonPath().getString("accessToken");
    }

    private int getAvailableBookId() {

        Response response = given()
                .baseUri(config.getApiBaseUrl())
                .when()
                .get("/books");

        response.then().statusCode(200);

        Integer bookId = response.jsonPath()
                .get("find { it.available == true }.id");

        if (bookId == null) {
            throw new IllegalStateException("No available books found");
        }

        return bookId;
    }

    private String createOrder(
            String accessToken,
            int bookId,
            String customerName) {

        String requestBody = """
                {
                    "bookId": %d,
                    "customerName": "%s"
                }
                """.formatted(bookId, customerName);

        Response response = given()
                .baseUri(config.getApiBaseUrl())
                .auth().oauth2(accessToken)
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/orders");

        response.then()
                .statusCode(201)
                .body("orderId", notNullValue());

        return response.jsonPath().getString("orderId");
    }

    private Response getOrder(
            String accessToken,
            String orderId) {

        return given()
                .baseUri(config.getApiBaseUrl())
                .auth().oauth2(accessToken)
                .when()
                .get("/orders/{id}", orderId);
    }

    private void deleteOrder(
            String accessToken,
            String orderId) {

        given()
                .baseUri(config.getApiBaseUrl())
                .auth().oauth2(accessToken)
                .when()
                .delete("/orders/{id}", orderId)
                .then()
                .statusCode(204);
    }

    @Test
    public void verifyClientRegistration() {

        String accessToken = generateAccessToken();

        assertFalse(accessToken.isBlank(), "Access token should not be empty");
    }

    @Test
    public void verifyCreateOrder() {

        String accessToken = generateAccessToken();

        int bookId = getAvailableBookId();

        String orderId = createOrder(
                accessToken, bookId, "QA Test User");

        try {
            assertFalse(orderId.isBlank(), "Order ID should not be empty");
        } finally {
            deleteOrder(accessToken, orderId);
        }
    }

    @Test
    public void verifyGetOrderById() {

        String accessToken = generateAccessToken();

        int bookId = getAvailableBookId();

        String customerName = "QA Test User";

        String orderId = createOrder(
                accessToken, bookId, customerName);

        try {

            Response response = getOrder(accessToken, orderId);

            response.then()
                    .statusCode(200)
                    .body("id", equalTo(orderId))
                    .body("bookId", equalTo(bookId))
                    .body("customerName", equalTo(customerName));

        } finally {
            deleteOrder(accessToken, orderId);
        }
    }

    private void updateOrder(
            String accessToken,
            String orderId,
            String customerName) {

        String requestBody = """
                {
                    "customerName": "%s"
                }
                """.formatted(customerName);

        given()
                .baseUri(config.getApiBaseUrl())
                .auth().oauth2(accessToken)
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .patch("/orders/{id}", orderId)
                .then()
                .log().ifValidationFails()
                .statusCode(204);
    }

    @Test
    public void verifyUpdateOrder() {

        String accessToken = generateAccessToken();

        int bookId = getAvailableBookId();

        String originalName = "QA Test User";

        String updatedName = "Updated QA User";

        String orderId = createOrder(
                accessToken, bookId, originalName);

        try {

            updateOrder(accessToken, orderId, updatedName);

            Response response = getOrder(accessToken, orderId);

            response.then()
                    .statusCode(200)
                    .body("id", equalTo(orderId))
                    .body("bookId", equalTo(bookId))
                    .body("customerName", equalTo(updatedName));

        } finally {
            deleteOrder(accessToken, orderId);
        }
    }

    @Test
    public void verifyDeleteOrder() {

        String accessToken = generateAccessToken();

        int bookId = getAvailableBookId();

        String orderId = createOrder(
                accessToken, bookId, "QA Test User");

        getOrder(accessToken, orderId)
                .then()
                .statusCode(200)
                .body("id", equalTo(orderId));

        deleteOrder(accessToken, orderId);

        getOrder(accessToken, orderId)
                .then()
                .statusCode(404);

    }

}
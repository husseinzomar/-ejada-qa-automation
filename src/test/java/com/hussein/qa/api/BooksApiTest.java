package com.hussein.qa.api;

import org.junit.jupiter.api.Test;
import com.hussein.qa.config.ConfigReader;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

public class BooksApiTest {

    private final ConfigReader config = new ConfigReader();

    private int getFirstBookId() {

        Response response = given()
                .baseUri(config.getApiBaseUrl())
                .when()
                .get("/books");

        response.then()
                .statusCode(200)
                .body("size()", greaterThan(0));

        return response.jsonPath().getInt("[0].id");
    }

    @Test
    public void verifyApiStatus() {

        given()
                .baseUri(config.getApiBaseUrl())
                .when()
                .get("/status")
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("status", equalTo("OK"));
    }

    @Test
    public void verifyGetAllBooks() {

        given()
                .baseUri(config.getApiBaseUrl())
                .when()
                .get("/books")
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .body("[0].id", notNullValue())
                .body("[0].name", notNullValue());
    }

    @Test
    public void verifyGetBookById() {

        int bookId = getFirstBookId();

        given()
                .baseUri(config.getApiBaseUrl())
                .when()
                .get("/books/{id}", bookId)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("id", equalTo(bookId))
                .body("name", notNullValue());
    }
}
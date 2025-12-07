package TestingAPI;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import utils.ConfigReader;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetTesting extends BaseTest {
    @Test(dependsOnMethods = "testCreateSport")
    public void testGetSports() {
        String accessToken = ConfigReader.get("TOKEN");
        Response response = given()
                .header("Authorization", "Bearer " + accessToken)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .when()
                .get("/sport-categories?is_paginate=false&per_page=&page=")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response();

        Integer firstId = response.path("result[0].id");
        System.out.println("First category ID: " + firstId);
        ConfigReader.set("id", String.valueOf(firstId));
    }
}

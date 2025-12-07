package TestingAPI;

import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.JSONUtils;

import static io.restassured.RestAssured.*;

public class PutTesting extends BaseTest {

    @Test(dependsOnMethods = "testGetSports")
    public void testUpdateSport() {

        String accessToken = ConfigReader.get("TOKEN");
        String categoryId = ConfigReader.get("id");
        String categoryUpdateName = "FootBall";
        String body = JSONUtils.getJson("update.json")
                .replace("{{name}}", categoryUpdateName);

        given()
                .header("Authorization", "Bearer " + accessToken)
                .contentType("application/json")
                .pathParam("id", categoryId)
                .body(body)
                .log().all()
                .when()
                .post("/sport-categories/update/{id}")
                .then()
                .log().all()
                .statusCode(200);
    }
}

package TestingAPI;

import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.JSONUtils;

import static io.restassured.RestAssured.*;

public class PostTesting extends BaseTest {

    @Test(dependsOnGroups = "login")
    public void testCreateSport() {

        String accessToken = ConfigReader.get("TOKEN");
        String categoryName = "Basket Ball";
        String body = JSONUtils.getJson("post.json")
                .replace("{{name}}", categoryName);

        given()
                .header("Authorization", "Bearer " + accessToken)
                .header("Accept", "application/json")
                .contentType("application/json")
                .body(body)
                .log().all()
                .when()
                .post("/sport-categories/create")
                .then()
                .log().all()
                .statusCode(200);
    }
}

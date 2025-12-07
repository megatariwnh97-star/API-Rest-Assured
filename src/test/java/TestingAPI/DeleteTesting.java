package TestingAPI;

import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.JSONUtils;

import static io.restassured.RestAssured.*;

public class DeleteTesting extends BaseTest {
    @Test(dependsOnMethods = "testUpdateSport")
    public void testDeleteSport() {
        String accessToken = ConfigReader.get("TOKEN");
        String categoryId = ConfigReader.get("id");

        given()
                .header("Authorization", "Bearer " + accessToken)
                .pathParam("id", categoryId)
                .when()
                .delete("/sport-categories/delete/{id}")
                .then()
                .statusCode(200);
    }
}

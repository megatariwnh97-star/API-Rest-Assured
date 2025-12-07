package TestingAPI;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.JSONUtils;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class LoginTest extends BaseTest {

    @Test(dependsOnGroups = "register", groups = "login")
    public void loginAndGetToken() {

        String Username = ConfigReader.get("username");
        String Password = ConfigReader.get("password");


        String jsonBody = JSONUtils.getJson("register.json");
        jsonBody = jsonBody.replace("{{email}}", Username)
                .replace("{{password}}", Password);

                given()
                        .contentType(ContentType.JSON)
                        .body(jsonBody.toString())
                        .when()
                        .post("/login")
                        .then()
                        .log().body()
                        .statusCode(200);
                        //.extract()
                        //.path("data.token");
        Response response = given()
                .contentType(ContentType.JSON)
                .body(jsonBody)
                .when()
                .post("/login")
                .then()
                .log().body()
                .statusCode(200)
                .extract().response();

        String fullToken = response.path("data.token");
        String accessToken = fullToken.split("\\|")[1];
        System.out.println("TOKEN: " + accessToken);
        ConfigReader.set("TOKEN", accessToken);
    }
}

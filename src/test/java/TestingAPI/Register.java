package TestingAPI;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.JSONUtils;

import static io.restassured.RestAssured.given;

public class Register extends BaseTest {
    @Test(groups = "register")
    public void testRegister() {

        String Email = "Testing" + System.currentTimeMillis() + "@mail.com";
        String Name = "Testing" + System.currentTimeMillis();

        String Password = ConfigReader.get("password");
        String Role = ConfigReader.get("role");

        ConfigReader.set("username", Email);
        ConfigReader.set("name", Name);

        String jsonBody = JSONUtils.getJson("register.json");
        jsonBody = jsonBody.replace("{{email}}", Email)
                .replace("{{name}}", Name)
                .replace("{{password}}", Password)
                .replace("{{c_password}}", Password)
                .replace("{{role}}", Role);

        given()
                .contentType(ContentType.JSON)
                .body(jsonBody.toString())
                .when()
                .post("/register")
                .then()
                .log().body()
                .statusCode(200);

        System.out.println("BASE URI = " + io.restassured.RestAssured.baseURI);
        System.out.println("REQUEST BODY = " + jsonBody);
        System.out.println("REGISTER SUCCESS with email: " + Email + " with role " + Role);
    }
}

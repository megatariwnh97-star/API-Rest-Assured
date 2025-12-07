package TestingAPI;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import utils.ConfigReader;

public class BaseTest {

    public static String AccessToken;

    @BeforeSuite
    public void setup() {
        String baseUrl = ConfigReader.get("base.url");
        RestAssured.baseURI = baseUrl;
    }
}

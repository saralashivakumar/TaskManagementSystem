package api;

import org.testng.annotations.BeforeClass;
import io.restassured.RestAssured;
import utils.ConfigReader;

public class APIBaseTest {

    @BeforeClass
    public void setup() {

        // 🔥 Get base URL from api_config.properties
        RestAssured.baseURI = ConfigReader.getAPI("baseUrl");

        System.out.println("Base URL: " + RestAssured.baseURI);
    }
}
package api;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class APIBaseTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://api.restful-api.dev";
    }
}
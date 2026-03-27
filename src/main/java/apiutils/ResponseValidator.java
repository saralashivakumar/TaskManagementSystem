package apiutils;
import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseValidator {

    public static void validateStatus(Response response, int expected) {
        Assert.assertEquals(response.getStatusCode(), expected);
    }

    public static void validateJson(Response response, String key, String expectedValue) {
        Assert.assertEquals(response.jsonPath().getString(key), expectedValue);
    }
}
package api;

import api.APIBaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginApiTest extends APIBaseTest {

    @Test
    public void testGetUsers() {

        Response response = ApiClient.get("/users");

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
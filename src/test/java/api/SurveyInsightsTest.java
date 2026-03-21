package api;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SurveyInsightsTest {

    @Test
    public void testSurveyInsights() {

        Response response = ApiClient.get("/api/dashboard/survey-insights");

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response: " + response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().get("data"));
    }
}
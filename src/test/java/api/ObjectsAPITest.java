package api;

import api.APIBaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ObjectsAPITest extends APIBaseTest {

    String objectId;

    // ✅ POST - Create Object
    @Test(priority = 1)
    public void testCreateObject() {

        String body = "{ \"name\": \"TestObject\", \"data\": { \"year\": 2025, \"price\": 1000 } }";

        Response response = ApiClient.post("/objects", body);

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

        objectId = response.jsonPath().getString("id");
        System.out.println("Created ID: " + objectId);
    }

    // ✅ PUT - Full Update
    @Test(priority = 2, dependsOnMethods = "testCreateObject")
    public void testUpdateObject() {

        String body = "{ \"name\": \"UpdatedObject\", \"data\": { \"year\": 2026, \"price\": 2000 } }";

        Response response = ApiClient.put("/objects/" + objectId, body);

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("name"), "UpdatedObject");
    }

    // ✅ PATCH - Partial Update
    @Test(priority = 3, dependsOnMethods = "testUpdateObject")
    public void testPatchObject() {

        String body = "{ \"name\": \"PatchedObject\" }";

        Response response = ApiClient.patch("/objects/" + objectId, body);

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("name"), "PatchedObject");
    }

    // ✅ DELETE - Delete Object
    @Test(priority = 4, dependsOnMethods = "testPatchObject")
    public void testDeleteObject() {

        Response response = ApiClient.delete("/objects/" + objectId);

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
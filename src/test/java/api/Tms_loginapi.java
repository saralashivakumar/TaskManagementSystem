package api;

import org.testng.annotations.Test;
import io.restassured.response.Response;
import apiutils.*;
import services.UserService;
import org.testng.Reporter;
import java.util.Map;
public class Tms_loginapi extends APIBaseTest {

	@Test(enabled = false)
	public void createUserTest() {

	    // Step 1: Read test data
	    Map<String, Object> data = JsonReader.getData();

	    System.out.println("Full Data: " + data);

	    Map<String, String> user = (Map<String, String>) data.get("login");

	    System.out.println("User Data: " + user);

	    if (user == null) {
	        throw new RuntimeException("login data missing in JSON");
	    }

	    // Step 2: Build payload
	    Map<String, Object> payload =
	            PayloadBuilder.createUser(user.get("username"), user.get("password"));

	    // Step 3: Call API
	    Response response = UserService.createUser(payload);

	    // Step 4: Print status
	    System.out.println(StatusCodeHandler.getMessage(response.getStatusCode()));

	    // Step 5: Validate
	    ResponseValidator.validateStatus(response, 200);
	}
	@Test
	public void createUserTes1t() {

	    Map<String, Object> data = JsonReader.getData();
	    Map<String, String> user = (Map<String, String>) data.get("login");

	    if (user == null) {
	        throw new RuntimeException("login data missing");
	    }

	    Map<String, Object> payload =
	            PayloadBuilder.createUser(user.get("username"), user.get("password"));

	    Response response = UserService.createUser(payload);

	    // ✅ Logs in TestNG Results
	    Reporter.log("User Data: " + user, true);
	    Reporter.log("Payload: " + payload, true);
	    Reporter.log("Response: " + response.getBody().asString(), true);

	    ResponseValidator.validateStatus(response, 200);
	}
}
package api;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import services.AuthService;
import reporting.ExtentListener;
import reporting.ExtentTestManager;

@Listeners(ExtentListener.class)
public class AuthTest {

    AuthService service = new AuthService();

    // 🔥 Common reusable method (Postman-like output)
    public void printResponse(Response res) {

        String body = res.asString();

        System.out.println("\n====== API RESPONSE ======");
        System.out.println("Status Code: " + res.getStatusCode());
        System.out.println("Response Body:");
        System.out.println(body);
        System.out.println("==========================\n");

        Reporter.log("Status Code: " + res.getStatusCode(), true);
        Reporter.log(body, true);

        // ✅ Extent Logs
        ExtentTestManager.getTest().info("Status Code: " + res.getStatusCode());
        ExtentTestManager.getTest().info("Response: " + body);
    }

    @Test(priority = 1)
    public void loginTest() {
        try {
            String token = apiutils.TokenManager.getToken();

            System.out.println("Login SUCCESS ✅");
            System.out.println("Token: " + token);

            Reporter.log("Token: " + token, true);

            // ✅ Extent
            ExtentTestManager.getTest().pass("Login SUCCESS ✅");
            ExtentTestManager.getTest().info("Token: " + token);

            Assert.assertNotNull(token);

        } catch (Exception e) {

            System.out.println("Login FAILED ❌");
            System.out.println(e.getMessage());

            Reporter.log("Login Failed: " + e.getMessage(), true);

            // ❌ Extent
            ExtentTestManager.getTest().fail("Login FAILED ❌");
            ExtentTestManager.getTest().fail(e.getMessage());

            Assert.fail();
        }
    }

    @Test(priority = 2)
    public void getMeTest() {

        Response res = service.getMe();

        printResponse(res);

        if (res.getStatusCode() == 200) {
            System.out.println("GetMe SUCCESS ✅");
            ExtentTestManager.getTest().pass("GetMe SUCCESS ✅");

        } else if (res.getStatusCode() == 401) {
            System.out.println("Unauthorized ❌");
            ExtentTestManager.getTest().fail("Unauthorized ❌");

        } else {
            System.out.println("Unexpected Error ❌");
            ExtentTestManager.getTest().fail("Unexpected Error ❌");
        }

        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(priority = 3)
    public void verifyOldPasswordTest() {

        Response res = service.verifyOldPassword("Shiva@1609");

        printResponse(res);

        if (res.getStatusCode() == 200) {
            System.out.println("Password Verified ✅");
            ExtentTestManager.getTest().pass("Password Verified ✅");

        } else if (res.getStatusCode() == 400) {
            System.out.println("Wrong Password ❌");
            ExtentTestManager.getTest().fail("Wrong Password ❌");
        }

        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(priority = 4)
    public void changePasswordTest() {

        Response res = service.changePassword("Shiva@1609", "Shiva@1609");

        printResponse(res);

        if (res.getStatusCode() == 200) {
            System.out.println("Password Changed ✅");
            ExtentTestManager.getTest().pass("Password Changed ✅");

        } else {
            System.out.println("Change Password Failed ❌");
            ExtentTestManager.getTest().fail("Change Password Failed ❌");
        }

        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(priority = 5)
    public void logoutTest() {

        Response res = service.logout();

        printResponse(res);

        if (res.getStatusCode() == 200) {
            System.out.println("Logout SUCCESS ✅");
            ExtentTestManager.getTest().pass("Logout SUCCESS ✅");

        } else {
            System.out.println("Logout Failed ❌");
            ExtentTestManager.getTest().fail("Logout Failed ❌");
        }

        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(priority = 6)
    public void forgotPasswordTest() {

        Response res = service.forgotPassword("test@gmail.com");

        printResponse(res);

        if (res.getStatusCode() == 200) {
            System.out.println("Email Sent ✅");
            ExtentTestManager.getTest().pass("Email Sent ✅");

        } else if (res.getStatusCode() == 404) {
            System.out.println("Email Not Found ❌");
            ExtentTestManager.getTest().fail("Email Not Found ❌");

        } else {
            System.out.println("Other Error ❌");
            ExtentTestManager.getTest().fail("Other Error ❌");
        }

        Assert.assertTrue(
                res.getStatusCode() == 200 ||
                res.getStatusCode() == 400 ||
                res.getStatusCode() == 404
        );
    }
}
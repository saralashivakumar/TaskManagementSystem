package api;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import services.AuthService;
import reporting.ExtentListener;
import reporting.ExtentTestManager;
import apiutils.ResponseLogger;   // ✅ FIXED IMPORT

@Listeners(ExtentListener.class)
public class AuthTest {

    // ✅ Service object (VERY IMPORTANT)
    AuthService service = new AuthService();

    @Test(priority = 1)
    public void loginTest() {
        try {
            String token = apiutils.TokenManager.getToken();

            System.out.println("Login SUCCESS ✅");
            System.out.println("Token: " + token);

            Reporter.log("Token: " + token, true);

            ExtentTestManager.getTest().pass("Login SUCCESS ✅");
            ExtentTestManager.getTest().info("Token: " + token);

            Assert.assertNotNull(token);

        } catch (Exception e) {

            System.out.println("Login FAILED ❌");
            System.out.println(e.getMessage());

            Reporter.log("Login Failed: " + e.getMessage(), true);

            ExtentTestManager.getTest().fail("Login FAILED ❌");
            ExtentTestManager.getTest().fail(e.getMessage());

            Assert.fail();
        }
    }

    @Test(priority = 2)
    public void getMeTest() {

        Response res = service.getMe();

        // ✅ Common reusable logger
        ResponseLogger.log(res);

        if (res.getStatusCode() == 200) {
            ExtentTestManager.getTest().pass("GetMe SUCCESS ✅");
        } else if (res.getStatusCode() == 401) {
            ExtentTestManager.getTest().fail("Unauthorized ❌");
        } else {
            ExtentTestManager.getTest().fail("Unexpected Error ❌");
        }

        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(priority = 3)
    public void verifyOldPasswordTest() {

        Response res = service.verifyOldPassword("Shiva@1609");

        ResponseLogger.log(res);

        if (res.getStatusCode() == 200) {
            ExtentTestManager.getTest().pass("Password Verified ✅");
        } else if (res.getStatusCode() == 400) {
            ExtentTestManager.getTest().fail("Wrong Password ❌");
        }

        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(priority = 4)
    public void changePasswordTest() {

        Response res = service.changePassword("Shiva@1609", "Shiva@1609");

        ResponseLogger.log(res);

        if (res.getStatusCode() == 200) {
            ExtentTestManager.getTest().pass("Password Changed ✅");
        } else {
            ExtentTestManager.getTest().fail("Change Password Failed ❌");
        }

        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(priority = 5)
    public void logoutTest() {

        Response res = service.logout();

        ResponseLogger.log(res);

        if (res.getStatusCode() == 200) {
            ExtentTestManager.getTest().pass("Logout SUCCESS ✅");
        } else {
            ExtentTestManager.getTest().fail("Logout Failed ❌");
        }

        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(priority = 6)
    public void forgotPasswordTest() {

        Response res = service.forgotPassword("test@gmail.com");

        ResponseLogger.log(res);

        if (res.getStatusCode() == 200) {
            ExtentTestManager.getTest().pass("Email Sent");
        } else if (res.getStatusCode() == 404) {
            ExtentTestManager.getTest().fail("Email Not Found");
        } else {
            ExtentTestManager.getTest().fail("Other Error");
        }

        Assert.assertTrue(
                res.getStatusCode() == 200 ||
                res.getStatusCode() == 400 ||
                res.getStatusCode() == 404
        );
    }
}
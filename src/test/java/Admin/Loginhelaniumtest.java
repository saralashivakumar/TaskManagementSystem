package Admin;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.Listeners;

import core.BaseTest;
import pages.LoginPage;
import reporting.ExtentListener;   // ✅ ADD THIS LINE

@Listeners(ExtentListener.class)
public class Loginhelaniumtest extends BaseTest {

    @Test
    public void loginTest() throws InterruptedException {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("BT1460", "12345");

        Thread.sleep(3000);
    }
}
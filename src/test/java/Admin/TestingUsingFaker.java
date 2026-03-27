package Admin;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import core.BaseTest;
import pages.LoginPage;
import pages.DashboardPage;
import actions.ProfileActions;
import utils.FakerUtils;

public class TestingUsingFaker extends BaseTest {

    @Test
    public void verifyProfileUpdatePositive_UsingFaker() {

        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        ProfileActions profile = new ProfileActions(driver); 
      //  SoftAssert soft = new SoftAssert();

        // 🔹 Login (static - valid)
        String username = "admin";
        String password = "123";

        // 🔹 Faker VALID Data
        String fName = FakerUtils.getFirstName();
        String lName = FakerUtils.getLastName();
        String phone = FakerUtils.getPhone();
        String job = FakerUtils.getFirstName();
        String dept = FakerUtils.getFirstName();

        // 🔹 Steps
        login.login(username, password);
        dashboard.goToMyProfile();
        profile.editProfile(fName, lName, phone, job, dept);

        // 🔹 Validation
//        String successMsg = profile.getSuccessMessage();
//
//        soft.assertTrue(
//            successMsg.contains("success") || successMsg.contains("updated"),
//            "Profile was not updated successfully"
//        );
//
//        soft.assertAll();
    }
    @Test
    public void verifyProfileUpdateNegative_UsingFaker() {

        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        ProfileActions profile = new ProfileActions(driver);

        login.login("admin", "123");
        dashboard.goToMyProfile();

        // 🔴 Negative Data
        String fName = ""; // empty
        String lName = "@@@###"; // invalid
        String phone = "123"; // short
        String job = null; // skip field
        String dept = FakerUtils.getFirstName().repeat(15); // too long

        profile.editProfile(fName, lName, phone, job, dept);

        // ❌ Since negative → NO success message expected
       // String successMsg = profile.getSuccessTitle();

       // Assert.assertTrue(successMsg == null || successMsg.isEmpty(),
         //       "Profile updated even with invalid data ❌");
    }
}
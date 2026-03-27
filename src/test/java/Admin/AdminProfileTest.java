package Admin;

import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;

import pages.LoginPage;
import pages.DashboardPage;
import actions.ProfileActions;   
import core.BaseTest;
import testdata.ProfileData;

public class AdminProfileTest extends BaseTest {

    @DataProvider(name = "adminData")
    public Object[][] getAdminData() {
        return ProfileData.getProfileDataByRole("admin");
    }

    @Test(dataProvider = "adminData")
    public void adminProfileUpdate(String username, String password,
                                   String fName, String lName,
                                   String phone, String job, String dept) {

        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        ProfileActions profile = new ProfileActions(driver); 

        login.login(username, password);
        dashboard.goToMyProfile();

        profile.editProfile(fName, lName, phone, job, dept);

     // ✅ Wait for popup
     new WebDriverWait(driver, Duration.ofSeconds(5))
         .until(ExpectedConditions.visibilityOfElementLocated(
             By.xpath("//*[contains(text(),'Profile Updated')]")
         ));

     // ✅ Page source validation
     String pageSource = driver.getPageSource();

     Assert.assertTrue(pageSource.contains("Profile Updated"),
             "Popup title not found");

     Assert.assertTrue(pageSource.contains("saved successfully"),
             "Popup message not found");
    }
}
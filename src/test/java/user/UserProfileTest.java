package user;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

import pages.LoginPage;
import pages.DashboardPage;
import actions.ProfileActions;   
import core.BaseTest;
import testdata.ProfileData;

public class UserProfileTest extends BaseTest {

    @DataProvider(name = "userData")
    public Object[][] getUserData() {
        return ProfileData.getProfileDataByRole("user");
    }

    @Test(dataProvider = "userData")
    public void userProfileUpdate(String username, String password,
                                 String fName, String lName,
                                 String phone, String job, String dept) {

        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        ProfileActions profile = new ProfileActions(driver); // ✅ FIX

        login.login(username, password);
        dashboard.goToMyProfile();

        profile.editProfile(fName, lName, phone, job, dept); // ✅ correct
    }
}
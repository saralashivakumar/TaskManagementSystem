package Manager;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

import pages.LoginPage;
import pages.DashboardPage;
import actions.ProfileActions;   // ✅ IMPORTANT
import core.BaseTest;
import testdata.ProfileData;

public class ManagerProfileTest extends BaseTest {

    @DataProvider(name = "managerData")
    public Object[][] getManagerData() {
        return ProfileData.getProfileDataByRole("manager");
    }

    @Test(dataProvider = "managerData")
    public void managerProfileUpdate(String username, String password,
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
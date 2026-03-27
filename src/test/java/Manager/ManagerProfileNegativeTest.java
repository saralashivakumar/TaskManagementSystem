package Manager;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.DashboardPage;
import actions.ProfileActions;   // ✅ FIX
import testdata.ProfileData;
import core.BaseTest;

public class ManagerProfileNegativeTest extends BaseTest {

    @DataProvider(name = "negativeData")
    public Object[][] getNegativeData() {
        return ProfileData.getNegativeProfileDataByRole("manager");
    }

    @Test(dataProvider = "negativeData")
    public void verifyProfileUpdateNegative(String username, String password,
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
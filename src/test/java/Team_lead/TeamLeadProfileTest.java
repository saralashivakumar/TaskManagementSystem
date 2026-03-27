package Team_lead;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

import pages.LoginPage;
import pages.DashboardPage;
import actions.ProfileActions;  
import core.BaseTest;
import testdata.ProfileData;

public class TeamLeadProfileTest extends BaseTest {

    @DataProvider(name = "teamleadData")
    public Object[][] getTeamLeadData() {
        return ProfileData.getProfileDataByRole("teamlead");
    }

    @Test(dataProvider = "teamleadData")
    public void teamLeadProfileUpdate(String username, String password,
                                      String fName, String lName,
                                      String phone, String job, String dept) {

        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        ProfileActions profile = new ProfileActions(driver); 

        login.login(username, password);
        dashboard.goToMyProfile();

        profile.editProfile(fName, lName, phone, job, dept); 
    }
}
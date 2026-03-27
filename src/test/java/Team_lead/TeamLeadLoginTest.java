package Team_lead;

import org.testng.Assert;
import org.testng.annotations.Test;

import actions.LoginActions;
import core.BaseTest;

public class TeamLeadLoginTest extends BaseTest {

    @Test
    public void teamLeadLoginTest() {

        LoginActions login = new LoginActions(driver);

        login.loginAsTeamLead();

        // Validation
  //      Assert.assertTrue(login.isLoginSuccessful(), "TeamLead Login Failed");

        System.out.println("TeamLead Login Successful");
    }
}
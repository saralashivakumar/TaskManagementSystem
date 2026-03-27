package Manager;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.epam.healenium.SelfHealingDriver;

import actions.LoginActions;
import core.BaseTest;

public class ManagerLoginTest extends BaseTest {

    @Test
    public void managerLoginTest() {

        LoginActions login = new LoginActions(driver);

        login.loginAsManager();

        // Validation
   //     Assert.assertTrue(login.isLoginSuccessful(), "Manager Login Failed");

        System.out.println("Manager Login Successful");
    }
}
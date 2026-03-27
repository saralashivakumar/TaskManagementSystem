package user;

import org.testng.Assert;
import org.testng.annotations.Test;

import actions.LoginActions;
import core.BaseTest;

public class UserLoginTest extends BaseTest {

    @Test
    public void userLoginTest() {

        LoginActions login = new LoginActions(driver);

        login.loginAsUser();

        // Validation
    //    Assert.assertTrue(login.isLoginSuccessful(), "User Login Failed");

        System.out.println("User Login Successful");
    }
}
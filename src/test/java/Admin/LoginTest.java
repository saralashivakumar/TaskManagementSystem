package Admin;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import actions.LoginActions;
import core.BaseTest;
@Listeners(listeners.TestListener.class)

public class LoginTest extends BaseTest {

    @Test(priority=1)
    public void verifyLogin() {
        LoginActions login = new LoginActions(driver);
        login.loginAsAdmin();
       
    }
    
//    @Test(priority=2)
//    public void invalidUsernameTest() {
//        LoginActions login = new LoginActions(driver);
//        login.login("wrongUser", "admin123");
//
//        Assert.assertFalse(login.isLoginSuccessful(), "Login should fail for invalid username");
//    }
    
//    @Test(priority=3)
//    public void invalidPasswordTest() {
//        LoginActions login = new LoginActions(driver);
//        login.login("admin", "wrongPass");
//
//        Assert.assertFalse(login.isLoginSuccessful(), "Login should fail for invalid password");
//    }
    
//    @Test(priority=4)
//    public void invalidCredentialsTest() {
//        LoginActions login = new LoginActions(driver);
//        login.login("wrongUser", "wrongPass");
//
//        Assert.assertFalse(login.isLoginSuccessful(), "Login should fail for invalid credentials");
//    }
    
//    @Test(priority=5)
//    public void emptyCredentialsTest() {
//        LoginActions login = new LoginActions(driver);
//        login.login("", "");
//
//        Assert.assertFalse(login.isLoginSuccessful(), "Login should fail for empty credentials");
//    }
    
//    @Test(priority=6)
//    public void emptyUsernameTest() {
//        LoginActions login = new LoginActions(driver);
//        login.login("", "admin123");
//
//        Assert.assertFalse(login.isLoginSuccessful(), "Login should fail for empty username");
//    }
//    @Test(priority=7)
//    public void emptyPasswordTest() {
//        LoginActions login = new LoginActions(driver);
//        login.login("admin", "");
//
//        Assert.assertFalse(login.isLoginSuccessful(), "Login should fail for empty password");
//    }
    
//    @Test(priority=8)
//    public void sqlInjectionTest() {
//        LoginActions login = new LoginActions(driver);
//        login.login("' OR '1'='1", "' OR '1'='1");
//
//        Assert.assertFalse(login.isLoginSuccessful(), "Login should fail for SQL injection");
//    }
    
//    @Test(priority=9)
//    public void specialCharacterTest() {
//        LoginActions login = new LoginActions(driver);
//        login.login("@@@@", "####");
//
//        Assert.assertFalse(login.isLoginSuccessful(), "Login should fail for special characters");
//    }
    
//    @Test(priority=10)
//    public void longInputTest() {
//        LoginActions login = new LoginActions(driver);
//        login.login("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 
//                    "bbbbbbbbbbbbbbbbbbbbbbbbbbbbbb");
//
//        Assert.assertFalse(login.isLoginSuccessful(), "Login should fail for long input");
//    }
    
//    @Test(priority=11)
//    public void caseSensitivityTest() {
//        LoginActions login = new LoginActions(driver);
//        login.login("ADMIN", "ADMIN123");
//
//        Assert.assertFalse(login.isLoginSuccessful(), "Login should fail for case mismatch");
//    }
   
}
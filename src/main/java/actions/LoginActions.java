package actions;

import com.epam.healenium.SelfHealingDriver;

import pages.LoginPage;
import utils.ConfigReader;

public class LoginActions {

    LoginPage loginPage;

    public LoginActions(SelfHealingDriver driver) {
        loginPage = new LoginPage(driver);
    }
    public void loginAsAdmin() {

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));
    }
    
    public boolean isLoginSuccessful() {
        return loginPage.isLoginSuccessful();
    }
    public void login(String username, String password) {
        loginPage.login(username, password);
    }
    
}
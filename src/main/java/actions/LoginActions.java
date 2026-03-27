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
            ConfigReader.getProperty("admin.username"),
            ConfigReader.getProperty("admin.password")
        );
    }

    public void loginAsManager() {
        loginPage.login(
            ConfigReader.getProperty("manager.username"),
            ConfigReader.getProperty("manager.password")
        );
    }

    public void loginAsTeamLead() {
        loginPage.login(
            ConfigReader.getProperty("teamlead.username"),
            ConfigReader.getProperty("teamlead.password")
        );
    }

    public void loginAsUser() {
        loginPage.login(
            ConfigReader.getProperty("user.username"),
            ConfigReader.getProperty("user.password")
        );
    }
    
}
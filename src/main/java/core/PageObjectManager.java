package core;

import com.epam.healenium.SelfHealingDriver;

import pages.LoginPage;
import pages.DashboardPage;

public class PageObjectManager {

    private SelfHealingDriver driver;

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    public PageObjectManager(SelfHealingDriver driver) {
        this.driver = driver;
    }

    public LoginPage getLoginPage() {

        if (loginPage == null) {
            loginPage = new LoginPage(driver);
        }

        return loginPage;
    }

    public DashboardPage getDashboardPage() {

        if (dashboardPage == null) {
            dashboardPage = new DashboardPage(driver);
        }

        return dashboardPage;
    }
}
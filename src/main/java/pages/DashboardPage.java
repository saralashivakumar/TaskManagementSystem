package pages;

import org.openqa.selenium.By;

import com.epam.healenium.SelfHealingDriver;

import core.BasePage;

public class DashboardPage extends BasePage {

    public DashboardPage(SelfHealingDriver driver) {
        super(driver);
    }

    By dashboard = By.id("dashboard");

    public boolean isDashboardVisible() {
        return driver.findElement(dashboard).isDisplayed();
    }
}
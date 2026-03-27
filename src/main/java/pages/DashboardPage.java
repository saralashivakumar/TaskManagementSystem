package pages;

import org.openqa.selenium.By;

import com.epam.healenium.SelfHealingDriver;
import core.BasePage;

public class DashboardPage extends BasePage {

    public DashboardPage(SelfHealingDriver driver) {
        super(driver);
    }

    // 👉 Locators
    By profileMenu = By.xpath("(//div[@class='flex items-center gap-2'])[1]//img");
    By myProfile = By.xpath("//div[contains(text(),'My Profile')]");

    // 👉 Action Method
    public void goToMyProfile() {

        driver.findElement(profileMenu).click();
        driver.findElement(myProfile).click();
    }
}
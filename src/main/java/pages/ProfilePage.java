package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.epam.healenium.SelfHealingDriver;
import core.BasePage;

public class ProfilePage extends BasePage {

    public WebDriverWait wait;
   

    public ProfilePage(SelfHealingDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
    }

    // 🔹 Locators (UNCHANGED)
    public By profilebtn = By.xpath("(//div[@class='flex items-center gap-2'])[1]//img");
    public By myprofilebtn = By.xpath("//div[contains(text(),'My Profile')]");
    public By editBtn = By.xpath("//button[text()='Edit']");
    public By firstName = By.xpath("//input[@id='firstName']");
    public By lastName = By.xpath("//input[@id='lastName']");
    public By phone = By.xpath("//input[@id='phone']");
    public By jobTitle = By.xpath("//input[@id='title']");
    public By department = By.xpath("//input[@id='department']");
    public By saveBtn = By.xpath("(//div[@class='flex justify-end pt-4 gap-3']//button)[2]");
    public By successTitle = By.xpath("//h2[contains(text(),'Profile Updated')]");
    public By successDesc = By.xpath("//p[contains(text(),'saved successfully')]"); 

    public String getSuccessTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successTitle)).getText();
    }

    public String getSuccessDescription() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successDesc)).getText();
    }
}
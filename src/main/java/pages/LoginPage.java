package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.epam.healenium.SelfHealingDriver;

import core.BasePage;

public class LoginPage extends BasePage {

	public LoginPage(SelfHealingDriver driver) {
	    super(driver);
	}

    By username = By.xpath("//input[@id='txtUsername']");
    By password = By.xpath("//input[@id='txtPassword']");
    By loginBtn = By.xpath("(//input[@id='btnLogin'])");

    public void login(String user, String pass) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for username
        wait.until(ExpectedConditions.visibilityOfElementLocated(username));
        type(username, user);

        // Wait for password
        wait.until(ExpectedConditions.visibilityOfElementLocated(password));
        type(password, pass);

        // Wait for button to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn));
        click(loginBtn);
    }
    public boolean isLoginSuccessful() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("dashboard"))
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void logout() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click profile / menu icon
        By profileIcon = By.xpath("//div[@class='fw-bold']");
        wait.until(ExpectedConditions.elementToBeClickable(profileIcon)).click();
         Thread.sleep(1000);
        // Click logout button
        By logoutBtn = By.xpath("//button[@type='submit']");
        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
        Thread.sleep(1000);
        
        // Wait until login page appears again
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("UserId")));
    }
   
}
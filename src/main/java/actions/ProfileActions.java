package actions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.epam.healenium.SelfHealingDriver;

import pages.ProfilePage;	

public class ProfileActions {

    SelfHealingDriver driver;
    ProfilePage page;

    public ProfileActions(SelfHealingDriver driver) {
        this.driver = driver;
        this.page = new ProfilePage(driver);
    }

    public void editProfile(String fName, String lName, String ph, String job, String dept)  {

    	page.wait.until(ExpectedConditions.elementToBeClickable(page.profilebtn)).click();

    	
    	page.wait.until(ExpectedConditions.visibilityOfElementLocated(page.myprofilebtn));

    	page.wait.until(ExpectedConditions.elementToBeClickable(page.myprofilebtn)).click();

        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,500)");

        page.wait.until(ExpectedConditions.elementToBeClickable(page.editBtn)).click();

        page.wait.until(ExpectedConditions.visibilityOfElementLocated(page.firstName)).clear();
        if (fName != null)
            page.wait.until(ExpectedConditions.visibilityOfElementLocated(page.firstName)).sendKeys(fName);

        page.wait.until(ExpectedConditions.visibilityOfElementLocated(page.lastName)).clear();
        if (lName != null)
            page.wait.until(ExpectedConditions.visibilityOfElementLocated(page.lastName)).sendKeys(lName);

        page.wait.until(ExpectedConditions.visibilityOfElementLocated(page.phone)).clear();
        if (ph != null)
            page.wait.until(ExpectedConditions.visibilityOfElementLocated(page.phone)).sendKeys(ph);

        page.wait.until(ExpectedConditions.visibilityOfElementLocated(page.jobTitle)).clear();
        if (job != null)
            page.wait.until(ExpectedConditions.visibilityOfElementLocated(page.jobTitle)).sendKeys(job);

        page.wait.until(ExpectedConditions.visibilityOfElementLocated(page.department)).clear();
        if (dept != null)
            page.wait.until(ExpectedConditions.visibilityOfElementLocated(page.department)).sendKeys(dept);

        page.wait.until(ExpectedConditions.elementToBeClickable(page.saveBtn)).click();
    }
    public String getSuccessTitle() {
        return page.getSuccessTitle();
    }

    public String getSuccessDescription() {
        return page.getSuccessDescription();
    }
    
}
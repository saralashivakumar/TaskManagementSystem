package core;

import org.openqa.selenium.By;
import com.epam.healenium.SelfHealingDriver;

public class BasePage {

	protected SelfHealingDriver driver;

	public BasePage(SelfHealingDriver driver) {
	    this.driver = driver;
	}

    protected void click(By locator) {
        driver.findElement(locator).click();
    }

    protected void type(By locator, String text) {
        driver.findElement(locator).clear();
        
        driver.findElement(locator).sendKeys(text);
    }

    protected String getText(By locator) {
        return driver.findElement(locator).getText();
    }
}
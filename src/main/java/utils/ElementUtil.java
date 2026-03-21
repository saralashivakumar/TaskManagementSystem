package utils;

import org.openqa.selenium.By;
import com.epam.healenium.SelfHealingDriver;
import org.openqa.selenium.WebElement;

public class ElementUtil {

	SelfHealingDriver driver;
	public ElementUtil(SelfHealingDriver driver) {
	    this.driver = driver;
	}

    public WebElement getElement(By locator) {

        return driver.findElement(locator);
    }

    public void click(By locator) {

        getElement(locator).click();
    }

    public void type(By locator, String text) {

        WebElement element = getElement(locator);
        element.clear();
        element.sendKeys(text);
    }
}
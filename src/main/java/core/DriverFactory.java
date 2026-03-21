package core;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.epam.healenium.SelfHealingDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    private static SelfHealingDriver driver;

    public static SelfHealingDriver createDriver() {

        if (driver == null) {

            WebDriverManager.chromedriver().setup();

            WebDriver delegate = new ChromeDriver();

            // Wrap Selenium driver with Healenium
            driver = SelfHealingDriver.create(delegate);

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }

        return driver;
    }

    public static SelfHealingDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
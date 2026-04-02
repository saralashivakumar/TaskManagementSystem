package core;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.epam.healenium.SelfHealingDriver;

public class BaseTest {

    protected static SelfHealingDriver driver;

    @BeforeMethod
    public void setUp() {

        try {
            System.out.println("Waiting for Healenium backend to be ready...");
            Thread.sleep(15000); // 🔥 VERY IMPORTANT (15 sec wait)
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver = DriverFactory.createDriver();

        driver.get("https://hrms.s6h.in/");
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
    }

    public static SelfHealingDriver getDriver() {
        return driver;
    }
}
package core;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.epam.healenium.SelfHealingDriver;

public class BaseTest {

    protected static SelfHealingDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = DriverFactory.createDriver();

        driver.get("http://172.30.0.250:9000/");
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
    }

    public static SelfHealingDriver getDriver() {
        return driver;
    }
}
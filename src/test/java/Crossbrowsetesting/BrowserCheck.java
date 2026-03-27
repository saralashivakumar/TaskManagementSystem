package Crossbrowsetesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserCheck {

    public static void main(String[] args) throws Exception {

        String url = "https://tms.brihaspathi.com/login";

        // ================== CHROME ==================
        try {
            WebDriverManager.chromedriver().setup();
            WebDriver chrome = new ChromeDriver();

            chrome.get(url);

            Thread.sleep(2000); // wait for page load

            if (chrome.getCurrentUrl().contains("brihaspathi")) {
                System.out.println("Chrome: PASS");
            } else {
                System.out.println("Chrome: FAIL");
            }

            chrome.quit();
        } catch (Exception e) {
            System.out.println("Chrome: ERROR");
        }

        // ================== EDGE ==================
        try {
            WebDriverManager.edgedriver().setup();
            WebDriver edge = new EdgeDriver();

            edge.get(url);

            Thread.sleep(2000);

            if (edge.getCurrentUrl().contains("brihaspathi")) {
                System.out.println("Edge: PASS");
            } else {
                System.out.println("Edge: FAIL");
            }

            edge.quit();
        } catch (Exception e) {
            System.out.println("Edge: ERROR (Driver issue / Internet issue)");
        }

        // ================== FIREFOX ==================
        try {
            WebDriverManager.firefoxdriver().setup();
            WebDriver firefox = new FirefoxDriver();

            firefox.get(url);

            Thread.sleep(2000);

            if (firefox.getCurrentUrl().contains("brihaspathi")) {
                System.out.println("Firefox: PASS");
            } else {
                System.out.println("Firefox: FAIL");
            }

            firefox.quit();
        } catch (Exception e) {
            System.out.println("Firefox: ERROR");
        }
    }
}
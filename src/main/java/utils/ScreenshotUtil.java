package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.epam.healenium.SelfHealingDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.apache.commons.io.FileUtils;

public class ScreenshotUtil {

    public static String takeScreenshot(WebDriver driver, String testName) {

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filePath = "reports/screenshots/" + testName + "_" + timestamp + ".png";

        try {
        	File src = ((TakesScreenshot) ((SelfHealingDriver) driver).getDelegate())
                    .getScreenshotAs(OutputType.FILE);

            File dest = new File(filePath);

            // Create folder if not exists
            dest.getParentFile().mkdirs();

            FileUtils.copyFile(src, dest);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return filePath;
    }
}
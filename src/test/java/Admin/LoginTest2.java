	package Admin;
	
	import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
	import com.epam.healenium.SelfHealingDriver;
	
	import core.BaseTest;
	import pages.LoginPage;
	import utils.ExcelUtils;
	@Listeners(listeners.TestListener.class)	
	public class LoginTest2 extends BaseTest {
		
		@Test
		public void loginWithExcelData() throws Exception {

		    ExcelUtils.setExcelFile("C:\\Users\\ADMIN\\Documents\\TestdataBG.xlsx", "testdata");

		    int rows = ExcelUtils.getRowCount();

		    for (int i = 1; i <= rows; i++) {

		        
		        setUp();   

		        String username = ExcelUtils.getCellData(i, 0);
		        String password = ExcelUtils.getCellData(i, 1);

		        LoginPage loginPage = new LoginPage(driver);

		        // 🔹 Login
		        loginPage.login(username, password);

		        if (loginPage.isLoginSuccessful()) {

		            System.out.println("Login success for: " + username);

		        } else {

		            System.out.println("Login failed for: " + username);
		        }

		       		        tearDown();  
		    }
		}
	    
	}
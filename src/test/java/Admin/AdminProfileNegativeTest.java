package Admin;
import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.Listeners;
import listeners.TestListener;
import pages.LoginPage;
import pages.DashboardPage;
import actions.ProfileActions;   
import testdata.ProfileData;
import core.BaseTest;
@Listeners(TestListener.class)
public class AdminProfileNegativeTest extends BaseTest {

//    @DataProvider(name = "negativeData")
//    public Object[][] getNegativeData() {
//        return ProfileData.getNegativeProfileDataByRole("admin");
//    }
//
//    @Test(dataProvider = "negativeData")
//    public void verifyProfileUpdateNegative(String username, String password,
//                                            String fName, String lName,
//                                            String phone, String job, String dept) {
//
//        LoginPage login = new LoginPage(driver);
//        DashboardPage dashboard = new DashboardPage(driver);
//        ProfileActions profile = new ProfileActions(driver); 
//
//        SoftAssert soft = new SoftAssert();
//
//        login.login(username, password);
//        dashboard.goToMyProfile();
//
//        profile.editProfile(fName, lName, phone, job, dept); 
//
//        
//
//        soft.assertAll();
//    }
    @Test
    public void verifyProfileUpdateNegative_TestDataInside() {
        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        ProfileActions profile = new ProfileActions(driver); 
        SoftAssert soft = new SoftAssert();
        // 🔹 Hardcoded test data (invalid data to simulate negative case)
        String username = "admin";
        String password = "123";
        String fName = "1234";
        String lName = "1234";
        String phone = "123";   // invalid phone
        String job = "sdfghjkl";
        String dept = "asdfsdf";
        login.login(username, password);
        dashboard.goToMyProfile();
        profile.editProfile(fName, lName, phone, job, dept); 
        if (fName.matches("\\d+")) {
            soft.fail("Application is accepting numeric values in First Name field");
        }

        // 🔥 MUST ADD THIS
        soft.assertAll();

        
    }    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
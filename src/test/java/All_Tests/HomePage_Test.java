package All_Tests;

import org.testng.annotations.Test;

import Base_Test.base;
import Base_Test.baseDocker;
import EcomFunctionality.HomePage;
import EcomFunctionality.Login;

public class HomePage_Test extends base{
    
    Login login;
    HomePage homePage;
    
    @Test
    public void validateHomePageNavigation() throws InterruptedException {
        
        // Perform valid login first
        login = new Login(driver);
        homePage = new HomePage(driver);
        login.ValidLogin();
        Thread.sleep(3000);
        // Navigate through all home page elements
        homePage.navigateAllHomePageElements();
           
    }
}


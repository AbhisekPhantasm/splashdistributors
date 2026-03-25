package All_Tests;

import org.testng.annotations.Test;

import Base_Test.base;
import Base_Test.baseDocker;
import EcomFunctionality.Footer;
import EcomFunctionality.Login;

public class Footer_Test extends base {
    
    Login login;
    Footer footer;
    
    @Test
    public void validateFooterNavigation() throws InterruptedException {
        
        // Perform valid login first
        login = new Login(driver);
        login.ValidLogin();
        Thread.sleep(3000);
        
        // Navigate through all footer elements
        footer = new Footer(driver);
        footer.navigateAllFooterElements();
        
    }
}
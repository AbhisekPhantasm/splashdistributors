package All_Tests;

import java.io.IOException;

import org.testng.annotations.Test;

import Base_Test.base;
import Base_Test.baseDocker;
import EcomFunctionality.Login;
import EcomFunctionality.Profile;

public class Profile_Test extends base{
    
    Login l1;
    Profile p;

    @Test
    public void ValidateProfile() throws InterruptedException, IOException{

        l1 = new Login(driver);
        p = new Profile(driver);
        
        l1.ValidLogin();
        p.executeProfileFlow();

    }

}

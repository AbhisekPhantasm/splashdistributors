package All_Tests;

import java.io.IOException;

import org.testng.annotations.Test;

import Base_Test.base;
import Base_Test.baseDocker;
import EcomFunctionality.Login;
import EcomFunctionality.Search;

public class Search_Test extends base {
    
    Login l1;
    Search s1;

    @Test
    public void ValidateSearch() throws InterruptedException, IOException {

        l1 = new Login(driver);
        s1 = new Search(driver);
        
        // First perform valid login
        l1.ValidLogin();
        // logInfo("Performed Valid Login for Search Test");
        Thread.sleep(3000);
//        
//        // Then perform valid search
        s1.validSearch();
        // logInfo("Performed Valid Search");
        Thread.sleep(2000);
        
        // Finally perform invalid search
        s1.invalidSearch();
//         logInfo("Performed Invalid Search");
        Thread.sleep(2000);

        s1.searchEnterKey();
        Thread.sleep(2000);
        
    }

}


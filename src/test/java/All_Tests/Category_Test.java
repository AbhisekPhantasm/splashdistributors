package All_Tests;

import org.testng.annotations.Test;

import Base_Test.base;
import Base_Test.baseDocker;
import EcomFunctionality.Categories;
import EcomFunctionality.Login;

public class Category_Test extends base{

    Login l1;
    Categories categories;
    
    @Test(priority = 1)
    public void categoryTest() throws InterruptedException {
        categories = new Categories(driver);
        l1 = new Login(driver);
        l1.ValidLogin();
        Thread.sleep(5000);
        driver.get("https://express.splashdistributors.com/product-category/new-arrivals");
//        categories.navigateToCategory();
        categories.navigateToAllCategories();
    }
     
}

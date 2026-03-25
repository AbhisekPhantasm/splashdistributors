package All_Tests;

import org.testng.annotations.Test;

import Base_Test.base;
import Base_Test.baseDocker;
import EcomFunctionality.Cart;
import EcomFunctionality.Login;

public class Cart_Test extends base {
    
    Login login;
    Cart cart;
    
    @Test
    public void validateCartFunctionality() throws InterruptedException {
        
        // Perform valid login first
        login = new Login(driver);
        login.ValidLogin();
        Thread.sleep(3000);
        
        // Test cart functionality (single variation)
        cart = new Cart(driver);
        cart.testCartFunctionality();
//        cart.testCartFunctionalityWithAllVariations();
        
    }
    
}


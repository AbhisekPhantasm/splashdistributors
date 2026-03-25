package All_Tests;

import org.testng.annotations.Test;

import Base_Test.base;
import Base_Test.baseDocker;
import EcomFunctionality.Login;
import EcomFunctionality.Products;

public class AddProduct extends baseDocker {
	
	Products products;
	Login l1;
	
	@Test(priority = 1)
	public void addMultipleProductsToCart() throws InterruptedException {
		
		products = new Products(driver);
		l1 = new Login(driver);
		
		// Perform valid login
		l1.ValidLogin();
		// Navigate to website, add 100+ products to cart, and move to checkout
		products.addMultipleProductsToCartAndCheckout();
		System.out.println("✅ Test completed: Added 100+ products to cart and navigated to checkout");
		
	}
}

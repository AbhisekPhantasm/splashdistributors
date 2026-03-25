package All_Tests;

import org.testng.annotations.Test;

import Base_Test.base;
import Base_Test.baseDocker;
import EcomFunctionality.Login;
import EcomFunctionality.OfferCheckup;

public class OfferCheckupTest extends base {
	
	OfferCheckup offerCheckup;
	Login l1;
	
	@Test(priority = 1)
	public void addAllProductsFromGlassCategory() throws InterruptedException {
		
		offerCheckup = new OfferCheckup(driver);
		l1 = new Login(driver);
		
		// Perform valid login
		l1.ValidLogin();
		Thread.sleep(2000);
		
		// Add all products from glass category to cart across all pages
		offerCheckup.addAllProductsFromGlassCategory();
		
		System.out.println("✅ Test completed: All products from Glass category added to cart");
		
	}
}


package All_Tests;

import org.testng.annotations.Test;

import Base_Test.base;
import Base_Test.baseDocker;
import EcomFunctionality.Login;

public class TaxCheckup extends base{
	
	Login l1;
	
	@Test (priority = 1)
	public void singleLimit() throws Exception {
		
		l1 = new Login(driver);
		
		l1.ValidLogin(); 
		Thread.sleep(5000);
		
	}
	
}

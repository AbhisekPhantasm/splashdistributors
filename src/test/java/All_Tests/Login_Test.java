package All_Tests;

import org.testng.annotations.Test;

import Base_Test.base;
import Base_Test.baseDocker;
import EcomFunctionality.Login;

public class Login_Test extends base{
	
	Login l1;
	
	@Test
	public void ValidateLoginTest() throws InterruptedException{
		
		// logInfo("Starting Login Test");
		l1 = new Login(driver);
		l1.InvalidLogin();
		// logInfo("Performed Invalid Login");
		// logPass("Invalid login test passed");
		Thread.sleep(3000);
		l1.ValidLogin();
		// logInfo("Performed Valid Login");
		// logPass("Valid login test passed");
	}

}

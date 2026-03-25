package Base_Test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

import Utils.ExtentReportsManager;
import Utils.ExtentTestNGListener;
import com.aventstack.extentreports.ExtentTest;

@Listeners(ExtentTestNGListener.class)
public class base {
	
protected WebDriver driver;
	
	@BeforeClass
	public void start() {
		
		driver = new FirefoxDriver();
		
		driver.manage().window().maximize();

		driver.get("https://express.splashdistributors.com/my-account?tab=login");		
//		driver.get("http://127.0.0.1:8000/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
				
	}
	
	
	@AfterClass
	public void teardown() throws InterruptedException {
		
//		 driver.quit();
		
	}
	
}

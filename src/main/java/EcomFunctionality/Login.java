package EcomFunctionality;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler; // ✅ Correct import
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ActionsUtils;
import io.restassured.path.json.JsonPath;
import net.bytebuddy.NamingStrategy.Suffixing.BaseNameResolver.ForGivenType;

public class Login {

    protected WebDriver driver;
    WebDriverWait wait;
    private ActionsUtils actionsUtils;

    public Login(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actionsUtils = new ActionsUtils(driver); 
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(xpath = "//input[@id='user_email']")
    private WebElement emailField;
    
    @FindBy(xpath = "(//input[@id='password'])")
    private WebElement passwordField;
    
    @FindBy(css = "div.active button")
    private WebElement loginButton;
    
    @FindBy(css = "button[class='swal2-confirm swal2-styled']")
    private WebElement okButton;
    
    @FindBy(css = "button[class='btn btn-success w-50']")
    private WebElement YesBtn;
    
    String[] Invalidusername = {
    	    "nonexistent_user_987654@gmail.com",      // well-formed but not present
    	    "user!@#$%^&*()@gmail.com",               // special characters
    	    "user with spaces@gmail.com",             // spaces inside
    	    "UPPERCASEONLY@G.COM",                // case-only variations
    	    "mixedCASEuser123@g.com",             // mixed-case
    	    "user\nnewLine@g.com",                // newline in username
    	    "user\twithTab@g.com",                // tab char
    	    "用户测试@测试.测试",                       // non-latin (unicode)
    	    "emoji_😊@g.com",                      // emoji in username
    	};

    	// Invalid / negative test password examples
    	String[] Invalidpassword = {
    	    "123",                          // too short / weak numeric
    	    "password",                     // common weak password
    	    "P@ss",                         // too short but with special char
    	    "p@$$w0rd!",                    // common pattern but might be rejected by servers
    	    "password with spaces",         // spaces included
    	    "паро́ль",                       // unicode password
    	    "newline\npass",                // contains newline
    	    "tab\tpass",                    // contains tab
    	};

    public void ValidLogin() throws InterruptedException {
    	
        actionsUtils.sendKeys(emailField, "abhisek@phantasm.co.in");
        actionsUtils.sendKeys(passwordField, "123456");
        // Use safeClick to handle element interception
        actionsUtils.safeClick(loginButton);
        wait.until(ExpectedConditions.visibilityOf(YesBtn));
        actionsUtils.safeClick(YesBtn);
        
    }
    
    
    public void InvalidLogin() throws InterruptedException {
    	
    	int pairs = Math.min(Invalidusername.length, Invalidpassword.length);
		
		for (int i = 0; i < pairs; i++) {
			
		try { emailField.clear(); } catch (Exception ignored) {}
	        actionsUtils.sendKeys(emailField, Invalidusername[i]);

        try { passwordField.clear(); } catch (Exception ignored) {}
        actionsUtils.sendKeys(passwordField, Invalidpassword[i]);
        
        // Use safeClick to handle element interception
        actionsUtils.safeClick(loginButton);
        
        Thread.sleep(1500);
        
		try {
		actionsUtils.safeClick(okButton);
		System.out.println("Checked the credential");
		} catch (Exception e) {
			System.out.println("Message Validation Error");
		}
		
		driver.navigate().refresh();
		
		}
		
    }


    public void clearCart() {
    	 Actions actions = new Actions(driver);
    	 
        driver.findElement(By.cssSelector("svg[data-testid='ShoppingBagOutlinedIcon']")).click();
        
        driver.findElement(By.xpath("//button[text()='VIEW CART']")).click();
        
        WebElement EmptyElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@class='cartTable_emptyBtn__bA8tE'])[1]")));
        actions.moveToElement(EmptyElement).perform();
        EmptyElement.click();
    	
        driver.findElement(By.cssSelector("img[class='img-fluid landingPages_imgLogo__CBb1g']")).click();
        
    }
    
    
    
}

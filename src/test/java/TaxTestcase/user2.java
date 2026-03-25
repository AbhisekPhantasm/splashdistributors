package TaxTestcase;

import java.time.Duration;

import org.checkerframework.checker.guieffect.qual.AlwaysSafe;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class user2 {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    @BeforeClass
    public void start() throws InterruptedException {
        driver = new EdgeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        actions = new Actions(driver);

        driver.get("https://express.americandistributorsllc.com/myaccount?tab=login");

        // Accept cookies / Yes button
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.yes-button"))).click();

        // Login
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user_email"))).sendKeys("abhisek+1@phantasm.co.in");
        driver.findElement(By.xpath("(//input[@name='password'])[1]")).sendKeys("123456");
        driver.findElement(By.cssSelector("button.login_btnLoginStyle__bEIwN")).click();
        Thread.sleep(5000);
    }

    @Test
    public void checkoutProduct() throws InterruptedException {
    	Actions actions = new Actions(driver);
    	
        // Search product
        WebElement searchBox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search for products…']"))
        );
        searchBox.sendKeys("OXBAR ASTRO MAZE BY POD");
        
        WebElement getElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='product flex flex-row items-center gap-4 no-underline text-gray-950 ']"))
            );
        
        getElement.click();

        // Add quantity
        WebElement plusButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='+']")));
        for (int i = 0; i < 2; i++) {
            plusButton.click();
        }
        
        driver.findElement(By.xpath("//button/span[text()='Add to cart']")).click();

        // Open cart
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("svg[data-testid='ShoppingBagOutlinedIcon']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("VIEW CART"))).click();
        Thread.sleep(5000);
        
        // Select pickup
        WebElement pickupElement = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[value='pickup']")));
        actions.moveToElement(pickupElement).click().perform();

        // Proceed to checkout
        WebElement proceedCheckout = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.cartDetail_proceedBtnStyle__b2m4R")));
        actions.moveToElement(proceedCheckout).click().perform();
        Thread.sleep(5000);
        
        // Select address
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div[class=' border-2 p-2']"))).click();

        // Step 1: Continue to shipping
        WebElement continueShipping = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Continue to shipping']")));
        actions.moveToElement(continueShipping).pause(Duration.ofSeconds(1)).click().perform();
        Thread.sleep(5000);
        
        // Step 2: Continue to payment
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Continue to payment']"))).click();
        Thread.sleep(5000);

        // Step 3: Select On Account
        WebElement onAccount = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='mt-5 card']//input[@type='radio']")));
        actions.moveToElement(onAccount).click().perform();

        // Final confirm
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='row']//button//img"))).click();
    }

    @AfterClass
    public void teardown() {
    	
    }
}

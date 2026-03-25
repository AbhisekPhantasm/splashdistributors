package EcomFunctionality;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ActionsUtils;

public class Profile {
    
    protected WebDriver driver;
    WebDriverWait wait;
    private ActionsUtils actionsUtils;
    
    public Profile(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actionsUtils = new ActionsUtils(driver);
        PageFactory.initElements(driver, this);
    }
    
    // Profile element
    @FindBy(xpath = "(//span[normalize-space()='abhis...'])[1]")
    private WebElement profile;
    
    // Dashboard link
    @FindBy(xpath = "(//a[normalize-space()='Dashboard'])[1]")
    private WebElement  dashboard;
    
    // Profile data container
    @FindBy(xpath = "(//div[@class='m-4'])[1]")
    private WebElement profiledata;
    
    // Orders link
    @FindBy(xpath = "(//a[normalize-space()='Orders'])[1]")
    private WebElement orders;
    
    // Orders list rows
    @FindBy(xpath = "//tbody/tr")
    private List<WebElement> ordersList;
    
    // Address link
    @FindBy(xpath = "(//a[normalize-space()='Address'])[1]")
    private WebElement address;
    
    //Phone Number element in Address
    @FindBy(xpath = "(//div[contains(text(),'Phone Number')])[1]")
    private WebElement phoneNumber;
    
    // Wishlist link
    @FindBy(xpath = "(//a[normalize-space()='Wishlist'])[1]")
    private WebElement wishlist;
    
    // Wishlisted items count
    @FindBy(xpath = "(//td[@class='text-success'])")
    private List<WebElement> wishlisted;
    
    /**
     * Clicks on profile element
     */
    public void clickProfile() throws InterruptedException {
    	Thread.sleep(5000);
        wait.until(ExpectedConditions.elementToBeClickable(profile));
        actionsUtils.click(profile);
        System.out.println("Clicked on Profile");
    }
    
    /**
     * Navigates to Dashboard and gets profile data
     */
    public void navigateToDashboardAndGetProfileData() throws InterruptedException {

        wait.until(ExpectedConditions.visibilityOf(dashboard));
        wait.until(ExpectedConditions.elementToBeClickable(dashboard));
        actionsUtils.click(dashboard);
        System.out.println("Clicked on Dashboard");
        Thread.sleep(2000);
        
        // Wait for profile data to be visible
        wait.until(ExpectedConditions.visibilityOf(profiledata));
        
        // Get all <p> tags within the profile data container
        List<WebElement> pTags = profiledata.findElements(org.openqa.selenium.By.tagName("p"));
        
        System.out.println("Profile Data Details:");
        for (int i = 0; i < pTags.size(); i++) {
            String text = pTags.get(i).getText();
            if (!text.isEmpty()) {
                System.out.println("Detail " + (i + 1) + ": " + text);
            }
        }
    }
    
    /**
     * Navigates to Orders and gets data from table, counts orders list
     */
    public void navigateToOrdersAndCount() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(orders));
        actionsUtils.click(orders);
        Thread.sleep(2000);
        
        // Wait for orders list to be present
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            org.openqa.selenium.By.xpath("//tbody/tr")));
        
        // Get orders count
        int ordersCount = ordersList.size();
        System.out.println("Total Orders Count: " + ordersCount);
        
        // Get data from each order row
        for (int i = 0; i < ordersList.size(); i++) {
            String orderText = ordersList.get(i).getText();
            if (!orderText.isEmpty()) {
                System.out.println("Order " + (i + 1) + ": " + orderText);
            }
        }
    }
    
    /**
     * Navigates to Address and takes scrollable full-page screenshot
     */
    public void navigateToAddressAndTakeScreenshot() throws InterruptedException, IOException {
        wait.until(ExpectedConditions.elementToBeClickable(address));
        actionsUtils.click(address);
        actionsUtils.scrollToElement(phoneNumber);
        System.out.println("Scrolled to Phone Number in Address");
        Thread.sleep(3000);
        actionsUtils.takeScreenshot("test-output/Address_Screenshot.png");
    }
    
    /**
     * Navigates to Wishlist and counts wishlisted items
     */
    public void navigateToWishlistAndCount() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(wishlist));
        actionsUtils.click(wishlist);
        Thread.sleep(2000);
        
        // Wait for wishlisted items to be present
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            org.openqa.selenium.By.xpath("(//td[@class='text-success'])")));
        
        // Count wishlisted items
        int wishlistedCount = wishlisted.size();
        System.out.println("Total Wishlisted Items Count: " + wishlistedCount);
    }
    
    /**
     * Complete profile flow - executes all profile operations in sequence
     */
    public void executeProfileFlow() throws InterruptedException, IOException {
        // Click profile
        clickProfile();
        
        // Navigate to Dashboard and get profile data
        navigateToDashboardAndGetProfileData();
        
        // Navigate to Orders and count
        navigateToOrdersAndCount();
        
        // Navigate to Address and take screenshot
        navigateToAddressAndTakeScreenshot();
        
        // Navigate to Wishlist and count
        navigateToWishlistAndCount();
        
    }
}

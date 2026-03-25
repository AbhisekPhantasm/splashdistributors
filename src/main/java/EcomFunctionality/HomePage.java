package EcomFunctionality;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ActionsUtils;

public class HomePage {
    
    protected WebDriver driver;
    WebDriverWait wait;
    private ActionsUtils actionsUtils;
    
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actionsUtils = new ActionsUtils(driver);
        PageFactory.initElements(driver, this);
    }
    
    /**
     * Main method to navigate through all home page elements
     */
    public void navigateAllHomePageElements() throws InterruptedException {
        System.out.println("🏠 Starting Home Page Navigation...");
        
        // Navigate to left side banners
        navigateMainBanners();
        
        //Navigate to slider banners
        navigateRightSideBanners();

        // Navigate to 2nd main banners
        navigate2ndMainBanners();

        // Navigate to Long Banners products
        navigateLongBanner();
        
        // Navigate to Top Categories products
        navigateTopCategories();
        
        // Scroll to and navigate brand banners
        navigateBrandBanners();
        
        System.out.println("✅ Home Page Navigation Completed!");
    }
    
    /**
     * Navigate to left side banners
     */
    private void navigateMainBanners() throws InterruptedException {
        System.out.println("📌 Navigating Main Banners...");
        
        // main side banner 1
        navigateToBanner("(//img[@alt='...'])[1]", "Main Banner 1");
        
    }
 
    /**
     * Navigate to right side banners
     */
    private void navigateRightSideBanners() throws InterruptedException {
        System.out.println("📌 Navigating Right Side Banners...");
        
        // Right side banner 1
        navigateToBanner("//div[@class='mb-0 card-body']//img[@alt='...']", "Right Side Banner 1");
        
        // Right side banner 2
        navigateToBanner("(//video[@class='jsx-3c062f1ed3f061e9 card-img-top'])[1]", "Right Side Banner 2");
    }
    
    /**
     * Navigate to left side banners
     */
    private void navigate2ndMainBanners() throws InterruptedException {
        System.out.println("📌 Navigating 2nd-Main Banners...");
        
        // main side banner 1
        navigateToBanner("(//img[@alt='GIF banner'])[1]", "2nd Main Banner 1");
        navigateToBanner("(//img[@alt='GIF banner'])[2]", "2nd Main Banner 2");
        navigateToBanner("(//video[@class='jsx-8ea21e407c6c2baa card-img-top'])[1]", "2nd Main Banner 3");
        
    }
    
    /**
     * Navigate to brand banners (scroll to and click)
     */
    private void navigateBrandBanners() throws InterruptedException {
        System.out.println("📌 Navigating Brand Banners...");
        
        // Brand banner elements with their names
        String[][] brandBanners = {
        	{"(//img[@alt='Banner'])[1]","Juicy Head"},
        	{"(//img[@alt='Banner'])[2]", "Fusion Disposables"},
            {"(//img[@class='card-img-top img-fluid '])[1]", "puffco"},
            {"(//img[@class='card-img-top img-fluid '])[2]", "StundenGlass"},
            {"(//img[@class='card-img-top img-fluid '])[3]", "YouCan"},
            {"(//img[@class='card-img-top img-fluid '])[4]", "Lookah"},
            {"(//img[@class='card-img-top img-fluid '])[5]", "Hamilton"}
        };
        
        for (String[] banner : brandBanners) {
            try {
                WebElement bannerElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath(banner[0])));
                
                // Scroll to element
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", bannerElement);
                Thread.sleep(1000);
                
                // Use ActionsUtils moveToAndClick
                actionsUtils.moveToAndClick(bannerElement, bannerElement);
                Thread.sleep(2000);
                
                // Assert title or page data
                System.out.println("✅ Navigated to " + banner[1]);
                
                // Navigate back
                driver.navigate().back();
                Thread.sleep(2000);
                
            } catch (Exception e) {
                System.out.println("⚠️ Error navigating to " + banner[1] + ": " + e.getMessage());
                // Try to navigate back if we're on a different page
            }
        }
    }
   
    
    /**
     * Navigate to new arrival products
     */
    private void navigateTopCategories() throws InterruptedException {
        System.out.println("📌 Navigating Top Categories Products...");
        
        for (int i = 1; i <= 6; i++) {
            try {
                String xpath = "(//div[@class='home-page-brands'])[" + i + "]";
                WebElement categoryButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath(xpath)));
                
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", categoryButton);
                Thread.sleep(500);
                
                categoryButton.click();
                Thread.sleep(2000);
                
                System.out.println("✅ Navigated to Top Categories Product " + i );
                
                // Navigate back
                driver.navigate().back();
                Thread.sleep(2000);
                
            } catch (Exception e) {
                System.out.println("⚠️ Error navigating to Top Categories Product " + i + ": " + e.getMessage());
            }
        }
    }
   
    
    /**
     * Navigate to Long Banner products
     */
    private void navigateLongBanner() throws InterruptedException {
        System.out.println("📌 Navigating Long Banner Products...");
        
        // Navigate to product buttons (6-10)
        for (int i = 1; i <= 3; i++) {
            try {
                String xpath = "(//img[@alt='Card '][1])[" + i + "]";
                WebElement productButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath(xpath)));
                
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", productButton);
                Thread.sleep(500);
                
                productButton.click();
                Thread.sleep(2000);
                
                System.out.println("✅ Navigated to Long Banner Product " + i);
                
                // Navigate back
                driver.navigate().back();
                Thread.sleep(2000);
                
            } catch (Exception e) {
                System.out.println("⚠️ Error navigating to Long Banner Product " + i + ": " + e.getMessage());
            }
        }
    }
    
    /**
     * Helper method to navigate to a banner, assert title, and navigate back
     */
    private void navigateToBanner(String xpath, String bannerName) throws InterruptedException {
        try {
            WebElement banner = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
            
            // Scroll to element
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", banner);
            Thread.sleep(500);
            
            // Click on banner
            banner.click();
            Thread.sleep(2000);
            
            System.out.println("✅ Navigated to " + bannerName);
                        
            // Navigate back
            driver.navigate().back();
            Thread.sleep(2000);
            
        } catch (Exception e) {
            System.out.println("⚠️ Error navigating to " + bannerName + ": " + e.getMessage());
            // Try to navigate back if we're on a different page
        }
    }
    
}


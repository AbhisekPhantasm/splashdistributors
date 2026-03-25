package EcomFunctionality;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Categories {
    
    protected WebDriver driver;
    WebDriverWait wait;
    
    public Categories(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }
    
    // Category elements using @FindBy
    @FindBy(xpath = "(//div[contains(text(),'ELIQUIDS')])[1]")
    private WebElement ELIQUIDS;
    
    @FindBy(xpath = "(//div[contains(text(),'SALT NIC')])[1]")
    private WebElement SALT_NIC;
    
    @FindBy(xpath = "(//div[contains(text(),'DISPOSABLE')])[1]")
    private WebElement DISPOSABLE;
    
    @FindBy(xpath = "(//div[contains(text(),'VAPE SHOP')])[1]")
    private WebElement VAPESHOP;
    
    @FindBy(xpath = "(//div[contains(text(),'BATTERIES')])[1]")
    private WebElement BATTERIES;
    
    @FindBy(xpath = "(//div[contains(text(),'SMOKE SHOP')])[1]")
    private WebElement SMOKESHOP;
    
    @FindBy(xpath = "(//div[contains(text(),'DISPENSARY PRODUCT')])[1]")
    private WebElement DISPENSARY;
    
    @FindBy(xpath = "(//div[contains(text(),'DELTA BLENDS')])[1]")
    private WebElement DELTABLENDS;
    
    @FindBy(xpath = "(//div[contains(text(),'DELTA 8/9/10')])[1]")
    private WebElement Delta;
    
    @FindBy(xpath = "(//div[contains(text(),'MUSHROOM')])[1]")
    private WebElement Mushroom;
    
    
    // Sort dropdown elements
    @FindBy(xpath = "(//select[@id='sort'])[1]")
    private WebElement sortDropdown1;
    
    @FindBy(xpath = "(//select[@id='sort'])[2]")
    private WebElement sortDropdown2;

    /**
     * Helper method to test a specific category
     */
    private void testCategory(WebElement category, String categoryName) throws InterruptedException {
        Actions actions = new Actions(driver);
        
        System.out.println("\n============================================================");
        System.out.println("Testing Category: " + categoryName);
        System.out.println("============================================================");
        
        // Click on category
        wait.until(ExpectedConditions.elementToBeClickable(category));
        actions.moveToElement(category).build().perform();
        Thread.sleep(600);
        actions.moveToElement(category).click().build().perform();
        Thread.sleep(3000);
        
        // Count initial products
        List<WebElement> products = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            By.cssSelector("h6[class='text-dark title-hover mt-1']")));
        int initialProductCount = products.size();
        System.out.println("Initial products found: " + initialProductCount);
        
        // Count pagination buttons
        List<WebElement> paginationButtons = driver.findElements(By.cssSelector(
            "button[class='MuiButtonBase-root MuiPaginationItem-root MuiPaginationItem-sizeMedium MuiPaginationItem-text MuiPaginationItem-circular MuiPaginationItem-page css-1xr9krm']"));
        int paginationCount = paginationButtons.size();
        System.out.println("Pagination buttons found: " + paginationCount);

        System.out.println("\n=== Testing Sort Dropdown 1 ===");
        String[] sortValues1 = {"popul", "latest", "plh", "phl"};
        
        for (String sortValue : sortValues1) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(sortDropdown1));
                Select select1 = new Select(sortDropdown1);
                select1.selectByValue(sortValue);
                Thread.sleep(3000); 

                products = driver.findElements(By.cssSelector("h6[class='text-dark title-hover mt-1']"));
                int productCount = products.size();
                System.out.println("Sort value '" + sortValue + "' - Product count: " + productCount);
                
            } catch (Exception e) {
                System.out.println("Error testing sort value '" + sortValue + "': " + e.getMessage());
            }
        }
        
        System.out.println("\n=== Testing Sort Dropdown 2 ===");
        String[] sortValues2 = {"18", "24", "36", "20"};
        
        for (String sortValue : sortValues2) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(sortDropdown2));
                Select select2 = new Select(sortDropdown2);
                select2.selectByValue(sortValue);
                Thread.sleep(3000); 
                products = driver.findElements(By.cssSelector("h6[class='text-dark title-hover mt-1']"));
                int productCount = products.size();
                System.out.println("Items per page '" + sortValue + "' - Product count: " + productCount);
                
            } catch (Exception e) {
                System.out.println("Error testing items per page '" + sortValue + "': " + e.getMessage());
            }
        }
    }
    
    /**
     * Navigate to category 1 (CBD) or single category and test
     */
    public void navigateToCategory() throws InterruptedException {
        testCategory(ELIQUIDS, "Batteries");
    }
    
    /**
     * Test all categories (1-17)
     */
    public void navigateToAllCategories() throws InterruptedException {
        // Array of all categories with their names
        WebElement[] categories = {
        	ELIQUIDS,
            SALT_NIC,
            DISPOSABLE,
            VAPESHOP,
            BATTERIES,
            SMOKESHOP,
            DISPENSARY,
            DELTABLENDS,
            Delta,
            Mushroom
        };
        
        String[] categoryNames = {
			"Eliquids",
			"Salt Nic",
			"Disposable",
			"Vape Shop",
			"Batteries",
			"Smoke Shop",
			"Dispensary Product",
			"Delta Blends",
			"Delta 8/9/10",
			"Mushroom"
        };
        
        // Test each category
        for (int i = 0; i < categories.length; i++) {
            try {
                testCategory(categories[i], categoryNames[i]);
                Thread.sleep(2000); // Small delay between categories
            } catch (Exception e) {
                System.out.println("❌ Error testing category " + (i + 1) + " (" + categoryNames[i] + "): " + e.getMessage());
                // Continue with next category
            }
        }
        
        System.out.println("\n============================================================");
        System.out.println("✅ Completed testing all categories");
        System.out.println("============================================================");
    }
    
}

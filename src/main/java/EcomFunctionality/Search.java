package EcomFunctionality;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ActionsUtils;

public class Search {
    
    protected WebDriver driver;
    WebDriverWait wait;
    private ActionsUtils actionsUtils;
    
    public Search(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actionsUtils = new ActionsUtils(driver);
        PageFactory.initElements(driver, this);
    }
    
    // Search input field
    @FindBy(xpath = "//input[@placeholder='Search for products…']")
    private WebElement searchBox;
    
    // Search results - product links
    @FindBy(xpath = "//a[@class='product flex flex-row items-center gap-4 no-underline text-gray-950 border-1 ']")
    private List<WebElement> productResults;
    
    // Valid search terms that should return results
    private String[] validSearchTerms = {
        "KRATOM",
        "OPMS",
        "GEEK BAR",
        "VAPE",
        "DISPOSABLE", 
        "CANABZYTHCPGUM"
    };
    
    // Invalid search terms that should not return results
    private String[] invalidSearchTerms = {
        "xyzabc123nonexistent",
        "!@#$%^&*()",
        "asdfghjklqwertyuiopzxcvbnm123456789",
        "nonexistentproduct12345",
        "invalidsearchterm999"
    };
    
    /**
     * Performs valid search and verifies that results are displayed
     */
    public void validSearch() throws InterruptedException {
        System.out.println("🔍 Starting valid search tests...");
        
        for (String searchTerm : validSearchTerms) {
            try {
                // Wait for search box to be visible
                wait.until(ExpectedConditions.visibilityOf(searchBox));
                Thread.sleep(500);
                
                // Clear and enter search term
                searchBox.click();
                Thread.sleep(300);
                searchBox.clear();
                Thread.sleep(300);
                actionsUtils.sendKeys(searchBox, searchTerm);
                Thread.sleep(3000); // Wait for search results to appear
                
                // Get product results (with timeout handling)
                List<WebElement> results;
                try {
                    // Wait for search results to be present (with timeout)
                    wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//a[@class='product flex flex-row items-center gap-4 no-underline text-gray-950 border-1 ']")));
                    results = driver.findElements(
                        By.xpath("//a[@class='product flex flex-row items-center gap-4 no-underline text-gray-950 border-1 ']"));
                } catch (Exception e) {
                    // If timeout occurs, check if any results exist
                    results = driver.findElements(
                        By.xpath("//a[@class='product flex flex-row items-center gap-4 no-underline text-gray-950 border-1 ']"));
                }
                
                if (results.size() > 0) {
                    System.out.println("✅ Valid search successful for: '" + searchTerm + "' - Found " + results.size() + " product(s)");
                    
                    // Display first few results
                    int displayCount = Math.min(3, results.size());
                    for (int i = 0; i < displayCount; i++) {
                        System.out.println("   Product " + (i + 1) + ": " + results.get(i).getText());
                    }
                } else {
                    System.out.println("⚠️ No results found for valid search term: '" + searchTerm + "'");
                }
                
                // Clear search box for next iteration
                Thread.sleep(1000);
                searchBox.click();
                Thread.sleep(300);
                searchBox.clear();
                Thread.sleep(500);
                
            } catch (Exception e) {
                System.out.println("❌ Error during valid search for term: '" + searchTerm + "' - " + e.getMessage());
            }
        }
        
        System.out.println("✅ Valid search tests completed");
    }
    
    /**
     * Performs valid search using Enter key, waits for results, navigates back, then does invalid search
     */
    public void searchEnterKey() throws InterruptedException {
        System.out.println("🔍 Starting search with Enter key tests...");
        
        // ========== VALID SEARCH ==========
        System.out.println("\n📋 Step 1: Valid Search with Enter Key");
        String validSearchTerm = validSearchTerms[0]; // Use first valid search term
        
        // Wait for search box visibility
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        Thread.sleep(500);
        
        // Clear and enter valid search term
        searchBox.click();
        Thread.sleep(300);
        searchBox.clear();
        Thread.sleep(300);
        actionsUtils.sendKeys(searchBox, validSearchTerm);
        Thread.sleep(500);
                
        // Wait for search results to be visible
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[@class='product flex flex-row items-center gap-4 no-underline text-gray-950 border-1 ']")));
            List<WebElement> validResults = driver.findElements(
                By.xpath("//a[@class='product flex flex-row items-center gap-4 no-underline text-gray-950 border-1 ']"));
            System.out.println("✅ Valid search results visible - Found " + validResults.size() + " product(s)");
        } catch (Exception e) {
            System.out.println("⚠️ Search results not visible or timeout: " + e.getMessage());
        }
        
        // Press Enter key
        searchBox.sendKeys(Keys.ENTER);
        System.out.println("✅ Pressed Enter key for valid search: '" + validSearchTerm + "'");
        Thread.sleep(2000);

        
        Thread.sleep(2000);
        
        // Navigate back to home page
        System.out.println("🏠 Navigating back to home page...");
        driver.get("https://americandistributorsllc.com/");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        System.out.println("✅ Returned to home page");
        
        // ========== INVALID SEARCH ==========
        System.out.println("\n📋 Step 2: Invalid Search with Enter Key");
        String invalidSearchTerm = invalidSearchTerms[0]; // Use first invalid search term
        
        // Wait for search box visibility
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        Thread.sleep(500);
        
        // Clear and enter invalid search term
        searchBox.click();
        Thread.sleep(300);
        searchBox.clear();
        Thread.sleep(300);
        actionsUtils.sendKeys(searchBox, invalidSearchTerm);
        Thread.sleep(500);
        
        // Press Enter key
        searchBox.sendKeys(Keys.ENTER);
        System.out.println("✅ Pressed Enter key for invalid search: '" + invalidSearchTerm + "'");
        Thread.sleep(2000);
        
        // Wait and check for search results (should be empty or show no results message)
        try {
            Thread.sleep(2000); // Wait for search to process
            List<WebElement> invalidResults = driver.findElements(
                By.xpath("//a[@class='product flex flex-row items-center gap-4 no-underline text-gray-950 border-1 ']"));
            
            if (invalidResults.size() == 0) {
                System.out.println("✅ Invalid search handled correctly - No results found (as expected)");
            } else {
                System.out.println("⚠️ Unexpected results found for invalid search - Found " + invalidResults.size() + " result(s)");
            }
            
            // Check for "no results" message
            try {
                WebElement noResultsMessage = driver.findElement(
                    By.cssSelector("p[class='no-data']"));
                System.out.println("   Message displayed: " + noResultsMessage.getText());
            } catch (Exception e) {
                // No message found, which is acceptable
            }
        } catch (Exception e) {
            System.out.println("⚠️ Error checking invalid search results: " + e.getMessage());
        }
        
        System.out.println("🏠 Navigating back to home page...");
        driver.get("https://americandistributorsllc.com/");
        
        System.out.println("\n✅ Search Enter Key tests completed");
    }
    
    /**
     * Performs invalid search and verifies that no results or appropriate message is displayed
     */
    public void invalidSearch() throws InterruptedException {
        System.out.println("🔍 Starting invalid search tests...");
        
        for (String searchTerm : invalidSearchTerms) {
            try {
                // Wait for search box to be visible
                wait.until(ExpectedConditions.visibilityOf(searchBox));
                Thread.sleep(500);
                
                // Clear and enter invalid search term
                searchBox.click();
                Thread.sleep(300);
                searchBox.clear();
                Thread.sleep(300);
                actionsUtils.sendKeys(searchBox, searchTerm);
                Thread.sleep(3000); // Wait for search to process
                
                // Check for search results
                List<WebElement> results = driver.findElements(
                    By.xpath("//a[@class='product flex flex-row items-center gap-4 no-underline text-gray-950 border-1 ']"));
                
                if (results.size() == 0) {
                    System.out.println("✅ Invalid search handled correctly for: '" + searchTerm + "' - No results found (as expected)");
                } else {
                    System.out.println("⚠️ Unexpected results found for invalid search term: '" + searchTerm + "' - Found " + results.size() + " result(s)");
                }
                
                // Check for "no results" message or similar
                try {
                    WebElement noResultsMessage = driver.findElement(
                        By.xpath("//*[contains(text(), 'No results') or contains(text(), 'not found') or contains(text(), 'No products')]"));
                    System.out.println("   Message displayed: " + noResultsMessage.getText());
                } catch (Exception e) {
                    // No message found, which is also acceptable
                }
                
                // Clear search box for next iteration
                Thread.sleep(1000);
                searchBox.click();
                Thread.sleep(300);
                searchBox.clear();
                Thread.sleep(500);
                
            } catch (Exception e) {
                System.out.println("❌ Error during invalid search for term: '" + searchTerm + "' - " + e.getMessage());
            }
        }
        
        System.out.println("✅ Invalid search tests completed");
    }
}


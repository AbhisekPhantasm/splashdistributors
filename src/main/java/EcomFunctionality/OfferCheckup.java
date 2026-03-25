package EcomFunctionality;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OfferCheckup {
    
    protected WebDriver driver;
    WebDriverWait wait;
    private Actions actions;
    private int totalProductsAdded = 0;
    private int currentPage = 1;
    
    // Selectors
    private static final String PRODUCT_IMAGE_SELECTOR = "img[class='card-img-top explore-img img-fluid']";
    private static final String NEXT_PAGE_BUTTON = "//button[@aria-label='Go to next page']//*[name()='svg']";
    private static final String CATEGORY_URL = "https://express.splashdistributors.com//product-category/mushroom";
    
    public OfferCheckup(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }
    
    /**
     * Main method to add all products from glass category to cart across all pages
     */
    public void addAllProductsFromGlassCategory() throws InterruptedException {
        System.out.println("🚀 Starting Offer Checkup - Adding all products from Glass category");
        System.out.println("📍 Navigating to: " + CATEGORY_URL);
        
        // Navigate to glass category page
        driver.get(CATEGORY_URL);
        Thread.sleep(3000);
        
        // Wait for page to load
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(PRODUCT_IMAGE_SELECTOR)));
        
        boolean hasNextPage = true;
        
        // Loop through all pages
        while (hasNextPage) {
            System.out.println("\n========================================");
            System.out.println("📄 Processing Page " + currentPage);
            System.out.println("========================================");
            
            // Find all products on current page
            List<WebElement> productImages = driver.findElements(By.cssSelector(PRODUCT_IMAGE_SELECTOR));
            System.out.println("🔍 Found " + productImages.size() + " products on page " + currentPage);
            
            if (productImages.isEmpty()) {
                System.out.println("⚠️ No products found on page " + currentPage);
                break;
            }
            
            // Add each product to cart
            for (int i = 0; i < productImages.size(); i++) {
                try {
                    System.out.println("\n--- Processing Product " + (i + 1) + " of " + productImages.size() + " on page " + currentPage + " ---");
                    
                    // Re-find elements as page might have changed
                    productImages = driver.findElements(By.cssSelector(PRODUCT_IMAGE_SELECTOR));
                    
                    if (i >= productImages.size()) {
                        System.out.println("⚠️ Product index out of bounds, skipping");
                        break;
                    }
                    
                    WebElement productImage = productImages.get(i);
                    
                    // Scroll to product image
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", productImage);
                    Thread.sleep(500);
                    
                    // Click on product image to open product page
                    productImage.click();
                    Thread.sleep(2000);
                    
                    // Add product to cart
                    if (addProductToCart()) {
                        totalProductsAdded++;
                        System.out.println("✅ Product " + (i + 1) + " added to cart (Total: " + totalProductsAdded + ")");
                    } else {
                        System.out.println("⚠️ Failed to add product " + (i + 1) + " to cart");
                    }
                    
                    // Navigate back to category page using browser back button
                    driver.navigate().back();
                    Thread.sleep(2000);
                    
                    // Wait for products to load again
                    wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(PRODUCT_IMAGE_SELECTOR)));
                    Thread.sleep(1000);
                    
                } catch (Exception e) {
                    System.out.println("❌ Error processing product " + (i + 1) + " on page " + currentPage + ": " + e.getMessage());
                    // Try to navigate back to category page
                    try {
                        driver.navigate().back();
                        Thread.sleep(2000);
                        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(PRODUCT_IMAGE_SELECTOR)));
                    } catch (Exception ex) {
                        System.out.println("❌ Failed to recover, reloading page: " + ex.getMessage());
                        // Fallback: reload category page and navigate to current page
                        driver.get(CATEGORY_URL);
                        Thread.sleep(2000);
                        if (currentPage > 1) {
                            navigateToPage(currentPage);
                        }
                        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(PRODUCT_IMAGE_SELECTOR)));
                    }
                    continue;
                }
            }
            
            // Check if next page exists
            hasNextPage = checkAndNavigateToNextPage();
            
            if (hasNextPage) {
                currentPage++;
                Thread.sleep(2000);
            }
        }
        
        System.out.println("\n========================================");
        System.out.println("✅ Offer Checkup Completed!");
        System.out.println("📊 Total Products Added: " + totalProductsAdded);
        System.out.println("📄 Total Pages Processed: " + currentPage);
        System.out.println("========================================");
    }
    
    /**
     * Adds current product to cart
     * Handles both single product and variation product scenarios
     */
    private boolean addProductToCart() {
        try {
            // Wait for page to load
            Thread.sleep(2000);
            
            // First check if "Out Of Stock" button is appearing
            List<WebElement> outOfStockButtons = driver.findElements(
                By.xpath("//button[text()='Out Of Stock']"));
            
            if (outOfStockButtons.size() > 0) {
                // Product is out of stock, skip adding to cart
                System.out.println("⚠️ Product is Out Of Stock - skipping add to cart");
                return false;
            }
            
            // Check for increment buttons (single or variation products)
            List<WebElement> incrementButtons = driver.findElements(
                By.xpath("//button[text()='+']"));
            
            if (incrementButtons.size() > 0) {
                // Product has increment buttons (single or variation)
                System.out.println("📦 Found " + incrementButtons.size() + " increment button(s)");
                
                // Click each increment button once (for single or variation products)
                for (int i = 0; i < incrementButtons.size(); i++) {
                    try {
                        WebElement incrementButton = incrementButtons.get(i);
                        // Scroll to button
                        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", incrementButton);
                        Thread.sleep(200);
                        // Click increment button once
                        incrementButton.click();
                        Thread.sleep(200);
                        System.out.println("✅ Clicked increment button " + (i + 1));
                    } catch (Exception e) {
                        System.out.println("⚠️ Failed to click increment button " + (i + 1) + ": " + e.getMessage());
                    }
                }
                
                Thread.sleep(500);
            } else {
                System.out.println("ℹ️ No increment buttons found - product quantity is already set");
            }
            
            // Now click "Add to cart" button
            WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div/button[text()='Bulk Cart']")));
            
            // Scroll to button
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", addToCartButton);
            Thread.sleep(500);
            
            // Hover and click
            actions.moveToElement(addToCartButton).perform();
            Thread.sleep(500);
            addToCartButton.click();
            
            Thread.sleep(2000);
            
            System.out.println("✅ Product added to cart successfully");
            return true;
            
        } catch (Exception e) {
            System.out.println("⚠️ Could not add product to cart: " + e.getMessage());
            // Try alternative selector for add to cart button
            try {
                WebElement altButton = driver.findElement(By.xpath("//button[contains(text(), 'Add to cart')]"));
                actions.moveToElement(altButton).perform();
                Thread.sleep(300);
                altButton.click();
                Thread.sleep(2000);
                System.out.println("✅ Product added to cart using alternative selector");
                return true;
            } catch (Exception ex) {
                System.out.println("❌ Failed to add product to cart: " + ex.getMessage());
                return false;
            }
        }
    }
    
    /**
     * Checks if next page exists and navigates to it
     * @return true if next page exists and navigation was successful, false otherwise
     */
    private boolean checkAndNavigateToNextPage() {
        try {
            // Check if next page button exists and is enabled
            List<WebElement> nextPageButtons = driver.findElements(By.xpath(NEXT_PAGE_BUTTON));
            
            if (nextPageButtons.isEmpty()) {
                System.out.println("ℹ️ No next page button found - pagination ended");
                return false;
            }
            
            // Check if button is disabled (pagination ended)
            WebElement nextPageButton = nextPageButtons.get(0);
            WebElement parentButton = (WebElement) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].closest('button');", nextPageButton);
            
            if (parentButton != null) {
                String disabled = parentButton.getAttribute("disabled");
                String ariaDisabled = parentButton.getAttribute("aria-disabled");
                
                if ("true".equals(disabled) || "true".equals(ariaDisabled)) {
                    System.out.println("ℹ️ Next page button is disabled - pagination ended");
                    return false;
                }
            }
            
            // Scroll to next page button
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", nextPageButton);
            Thread.sleep(500);
            
            // Click next page button
            parentButton = (WebElement) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].closest('button');", nextPageButton);
            
            if (parentButton != null) {
                parentButton.click();
            } else {
                nextPageButton.click();
            }
            
            Thread.sleep(3000); // Wait for page to load
            
            // Verify we're on a new page by checking if products are loaded
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(PRODUCT_IMAGE_SELECTOR)));
            
            System.out.println("✅ Navigated to next page");
            return true;
            
        } catch (Exception e) {
            System.out.println("ℹ️ Could not navigate to next page (pagination may have ended): " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Navigates to a specific page number
     */
    private void navigateToPage(int pageNumber) {
        try {
            // Navigate to first page
            driver.get(CATEGORY_URL);
            Thread.sleep(2000);
            
            // Click next page button (pageNumber - 1) times
            for (int i = 1; i < pageNumber; i++) {
                List<WebElement> nextPageButtons = driver.findElements(By.xpath(NEXT_PAGE_BUTTON));
                if (!nextPageButtons.isEmpty()) {
                    WebElement nextPageButton = nextPageButtons.get(0);
                    WebElement parentButton = (WebElement) ((JavascriptExecutor) driver).executeScript(
                        "return arguments[0].closest('button');", nextPageButton);
                    
                    if (parentButton != null) {
                        String disabled = parentButton.getAttribute("disabled");
                        String ariaDisabled = parentButton.getAttribute("aria-disabled");
                        
                        if ("true".equals(disabled) || "true".equals(ariaDisabled)) {
                            System.out.println("⚠️ Cannot navigate to page " + pageNumber + " - pagination ended at page " + i);
                            return;
                        }
                        
                        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", parentButton);
                        Thread.sleep(500);
                        parentButton.click();
                        Thread.sleep(2000);
                    }
                }
            }
            
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(PRODUCT_IMAGE_SELECTOR)));
            
        } catch (Exception e) {
            System.out.println("⚠️ Error navigating to page " + pageNumber + ": " + e.getMessage());
        }
    }


    
}


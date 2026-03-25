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


public class Products {
    
    protected WebDriver driver;
    WebDriverWait wait;
    private Actions actions;
    private int productsAdded = 0;
    private static final int TARGET_PRODUCTS = 100;

    public Products(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }
    
    /**
     * Navigates to the website and adds 100+ products to cart, then moves to checkout
     */
    public void addMultipleProductsToCartAndCheckout() throws InterruptedException {
        
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Search for products…']")));
        Thread.sleep(2000);
        System.out.println("🚀 Starting to add products to cart...");
        
        // List of product search terms - you can expand this list
        String[] productSearchTerms = {
            "Glass","KRATOM", "OPMS", "GEEK BAR", "OPIA", "STAX", "FOGER", "OXBAR",
            "DISPOSABLE", "EXTRACT", "TABLET", "LIQUID", "PULSE", "BIT",
            "VAPE", "POD", "ELIQUID", "NICOTINE", "KAVA", "DELTA", "CBD",
            "THC", "SMOK", "VOOPOO", "UWELL", "CALIBURN", "NORD", "NOVO"
        };
        
        // Add products by searching
        for (String searchTerm : productSearchTerms) {
            if (productsAdded >= TARGET_PRODUCTS) {
                System.out.println("✅ Target of " + TARGET_PRODUCTS + " products reached!");
                break;
            }
            
            try {
                addProductsFromSearch(searchTerm);
            } catch (Exception e) {
                System.out.println("⚠️ Error adding products for search term: " + searchTerm + " - " + e.getMessage());
                continue;
            }
        }
        
        // If we haven't reached 100 products, try browsing categories
        if (productsAdded < TARGET_PRODUCTS) {
            System.out.println("📦 Browsing categories to add more products...");
            addProductsFromCategories();
        }
        
        System.out.println("✅ Total products added to cart: " + productsAdded);
        
        // Navigate to checkout
        navigateToCheckout();
    }
    
    /**
     * Searches for products and adds them to cart
     */
    private void addProductsFromSearch(String searchTerm) throws InterruptedException {
        try {
            // Find and clear search box, then enter search term
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Search for products…']")));
            
            // Clear existing text by selecting all and deleting
            searchBox.click();
            Thread.sleep(300);
            searchBox.clear();
            Thread.sleep(300);
            searchBox.sendKeys(searchTerm);
            Thread.sleep(3000); // Wait for search results to appear
            
            // Get all product links from search results
            List<WebElement> productLinks = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//a[@class='product flex flex-row items-center gap-4 no-underline text-gray-950 ']")));
            
            System.out.println("🔍 Found " + productLinks.size() + " products for search: " + searchTerm);
            
            if (productLinks.isEmpty()) {
                System.out.println("⚠️ No products found for search term: " + searchTerm);
                return;
            }
            
            // Add products from search results (limit to avoid too many from same search)
            int maxProductsPerSearch = Math.min(10, productLinks.size());
            for (int i = 0; i < maxProductsPerSearch && productsAdded < TARGET_PRODUCTS; i++) {
                try {
                    // Re-search if needed (after navigating back, search results disappear)
                    if (i > 0) {
                        searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//input[@placeholder='Search for products…']")));
                        searchBox.click();
                        Thread.sleep(300);
                        searchBox.clear();
                        Thread.sleep(300);
                        searchBox.sendKeys(searchTerm);
                        Thread.sleep(3000);
                        
                        // Re-find product links
                        productLinks = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                            By.xpath("//a[@class='product flex flex-row items-center gap-4 no-underline text-gray-950 ']")));
                        
                        if (productLinks.isEmpty() || i >= productLinks.size()) {
                            System.out.println("⚠️ No more products available for this search term");
                            break;
                        }
                    }
                    
                    // Scroll to product link
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", productLinks.get(i));
                    Thread.sleep(500);
                    
                    // Click on product
                    productLinks.get(i).click();
                    Thread.sleep(4000); // Wait for product page to load
                    
                    // Add product to cart
                    if (addProductToCart()) {
                        productsAdded++;
                        System.out.println("✅ Product " + productsAdded + " added to cart");
                    }
                    
                    // Go back to homepage to search again
                    driver.navigate().back();
                    Thread.sleep(3000);
                    
                    // Wait for page to load
                    wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//input[@placeholder='Search for products…']")));
                    
                } catch (Exception e) {
                    System.out.println("⚠️ Error adding product " + (i + 1) + ": " + e.getMessage());
                    e.printStackTrace();
                    // Try to go back to homepage
                    try {
                        driver.navigate().back();
                        Thread.sleep(3000);
                        wait.until(ExpectedConditions.presenceOfElementLocated(
                            By.xpath("//input[@placeholder='Search for products…']")));
                    } catch (Exception ex) {
                        // If back fails, navigate to homepage
                        driver.get("https://americandistributorsllc.com/");
                        Thread.sleep(3000);
                        wait.until(ExpectedConditions.presenceOfElementLocated(
                            By.xpath("//input[@placeholder='Search for products…']")));
                    }
                }
            }
            
        } catch (Exception e) {
            System.out.println("⚠️ Error in search for term: " + searchTerm + " - " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Adds products from category pages
     */
    private void addProductsFromCategories() throws InterruptedException {
        try {
            // Try to find category links or product listing pages
            // This is a fallback method - adjust selectors based on actual website structure
            List<WebElement> productCards = driver.findElements(
                By.cssSelector("a[href*='/product/'], a[href*='/products/'], .product-card, .product-item"));
            
            if (productCards.isEmpty()) {
                // Try alternative selectors
                productCards = driver.findElements(By.xpath("//a[contains(@href, 'product')]"));
            }
            
            System.out.println("📦 Found " + productCards.size() + " products on current page");
            
            int productsToAdd = Math.min(productCards.size(), TARGET_PRODUCTS - productsAdded);
            for (int i = 0; i < productsToAdd && productsAdded < TARGET_PRODUCTS; i++) {
                try {
                    WebElement productCard = productCards.get(i);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", productCard);
                    Thread.sleep(500);
                    
                    productCard.click();
                    Thread.sleep(3000);
                    
                    if (addProductToCart()) {
                        productsAdded++;
                        System.out.println("✅ Product " + productsAdded + " added to cart");
                    }
                    
                    driver.navigate().back();
                    Thread.sleep(2000);
                    
                    // Re-find product cards
                    productCards = driver.findElements(
                        By.cssSelector("a[href*='/product/'], a[href*='/products/'], .product-card, .product-item"));
                    
                } catch (Exception e) {
                    System.out.println("⚠️ Error adding product from category: " + e.getMessage());
                    try {
                        driver.navigate().back();
                        Thread.sleep(2000);
                    } catch (Exception ex) {
                        // Continue to next product
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("⚠️ Error browsing categories: " + e.getMessage());
        }
    }
    
    /**
     * Adds current product to cart
     * Handles both single product and variation product scenarios
     */
    private boolean addProductToCart() {
        try {
            // Wait for page to load
            Thread.sleep(2000);
            
            // Check for increment buttons (single or variation products)
            List<WebElement> incrementButtons = driver.findElements(
                By.cssSelector("button[class='px-2.5 py-1.5 symbol-left']"));
            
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
                        Thread.sleep(200); // Small delay for stability
                        System.out.println("✅ Clicked increment button " + (i + 1));
                    } catch (Exception e) {
                        System.out.println("⚠️ Failed to click increment button " + (i + 1) + ": " + e.getMessage());
                    }
                }
                
                Thread.sleep(500); // Wait after all increments
            } else {
                System.out.println("ℹ️ No increment buttons found - product quantity is already set");
            }
            
            // Now click "Add to cart" button
            WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button/span[text()='Add to cart']")));
            
            // Scroll to button
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", addToCartButton);
            Thread.sleep(500);
            
            // Hover and click (matching the pattern from ProductLimit.java)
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
     * Navigates to checkout page
     */
    private void navigateToCheckout() throws InterruptedException {
        System.out.println("🛒 Navigating to checkout...");
        
        try {
            // Click on cart icon
            WebElement cartIcon = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("svg[data-testid='ShoppingBagOutlinedIcon']")));
            cartIcon.click();
            Thread.sleep(2000);
            
            // Click on VIEW CART button (matching pattern from working code)
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='VIEW CART']")));
            driver.findElement(By.xpath("//button[text()='VIEW CART']")).click();
            Thread.sleep(3000);
            
            System.out.println("✅ Successfully navigated to checkout page!");
            
        } catch (Exception e) {
            System.out.println("❌ Error navigating to checkout: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
    
    /**
     * Alternative method: Add products using a predefined list
     */
    public void addProductsFromList(List<String> productNames) throws InterruptedException {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Search for products…']")));
        Thread.sleep(2000);
        
        for (String productName : productNames) {
            if (productsAdded >= TARGET_PRODUCTS) {
                break;
            }
            
            try {
                WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@placeholder='Search for products…']")));
                searchBox.click();
                Thread.sleep(300);
                searchBox.clear();
                Thread.sleep(300);
                searchBox.sendKeys(productName);
                Thread.sleep(3000); // Wait for search results
                
                WebElement productLink = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[@class='product flex flex-row items-center gap-4 no-underline text-gray-950 ']")));
                productLink.click();
                Thread.sleep(4000);
                
                if (addProductToCart()) {
                    productsAdded++;
                    System.out.println("✅ Product " + productsAdded + ": " + productName + " added to cart");
                }
                
                driver.navigate().back();
                Thread.sleep(3000);
                wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//input[@placeholder='Search for products…']")));
                
            } catch (Exception e) {
                System.out.println("⚠️ Error adding product: " + productName + " - " + e.getMessage());
                e.printStackTrace();
                // Try to navigate back to homepage
                try {
                    driver.navigate().back();
                    Thread.sleep(3000);
                } catch (Exception ex) {
                    driver.get("https://americandistributorsllc.com/");
                    Thread.sleep(3000);
                }
            }
        }
        
        navigateToCheckout();
    }
}

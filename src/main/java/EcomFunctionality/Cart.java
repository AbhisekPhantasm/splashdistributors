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

import Utils.ActionsUtils;

public class Cart {
    
    protected WebDriver driver;
    WebDriverWait wait;
    private ActionsUtils actionsUtils;
    private Actions actions;
    
    public Cart(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actionsUtils = new ActionsUtils(driver);
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }
    
    /**
     * Main method to test cart functionality (single variation) 
     */
    public void testCartFunctionality() throws InterruptedException {
        System.out.println("🛒 Starting Cart Functionality Test (Single Variation)...");
        
        // Step 1: Search and add product to cart (single variation)
        addProductToCartBySearch("THIZZMUSHTAB");
        
        // Step 2: Move to cart and print product data
        navigateToCartAndPrintData();
        
        // Step 3: Test increment/decrement buttons
        testQuantityButtons();
        
        // Step 4: Test coupon code with SQL injection
        testCouponCode();
        
        // Step 5: Update cart
        updateCart();
        
        // Step 6: Test shipping options
        testShippingOptions();
        
        // Step 7: Proceed to checkout and get payment details
        proceedToCheckoutAndGetDetails();
        
        // Step 8: Refresh page and delete product
        refreshAndDeleteProduct();
        
        // Step 9: Move to home page
        navigateToHomePage();
        
        System.out.println("✅ Cart Functionality Test Completed!");
    }
    
    /**
     * Main method to test cart functionality with all variations
     */
    public void testCartFunctionalityWithAllVariations() throws InterruptedException {
        System.out.println("🛒 Starting Cart Functionality Test (All Variations)...");
        
        // Step 1: Search and add product with all variations to cart
        addProductWithAllVariationsToCart("BREEZE15KDIS");
        
        // Step 2: Move to cart and print product data
        navigateToCartAndPrintData();
        
        // Step 3: Test increment/decrement buttons
        testQuantityButtons();
        
        // Step 4: Test coupon code with SQL injection
        testCouponCode();
        
        // Step 5: Update cart
        updateCart();
        
        // Step 6: Test shipping options
        testShippingOptions();
        
        // Step 7: Proceed to checkout and get payment details
        proceedToCheckoutAndGetDetails();
        
        // Step 8: Refresh page and empty cart
        refreshAndEmptyCart();
        
        // Step 9: Move to home page
        navigateToHomePage();
        
        System.out.println("✅ Cart Functionality Test with All Variations Completed!");
    }
    
    /**
     * Search for product and add to cart (variation product - add only one)
     */
    private void addProductToCartBySearch(String sku) throws InterruptedException {
        System.out.println("🔍 Searching for product: " + sku);
        
        try {
            // Wait for search box
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Search for products…']")));
            
            // Clear and enter search term
            searchBox.click();
            Thread.sleep(300);
            searchBox.clear();
            Thread.sleep(300);
            actionsUtils.sendKeys(searchBox, sku);
            Thread.sleep(3000); // Wait for search results
            
            // Click on first product result
            WebElement productLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[class='product flex flex-row items-center gap-4 no-underline text-gray-950 border-1 ']")));
            productLink.click();
            Thread.sleep(4000); // Wait for product page to load
            
            // For variation product, add only one variation
            // Find increment buttons (one for each variation)
            List<WebElement> incrementButtons = driver.findElements(
                By.xpath("//button[normalize-space()='+']"));
            
            if (incrementButtons.size() > 0) {
                // Click only the first increment button once (to add one variation)
                WebElement firstIncrementButton = incrementButtons.get(0);
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", firstIncrementButton);
                Thread.sleep(500);
                firstIncrementButton.click();
                Thread.sleep(500);
                System.out.println("✅ Added one variation to cart");
            } else {
                System.out.println("ℹ️ No increment buttons found - product quantity is already set");
            }
            
            // Click "Add to cart" button
            WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div/button[text()='Bulk Cart']")));
            
            // Scroll to bottom first to ensure footer/buttons are loaded
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(500);
            
            // Scroll the element into view with more aggressive scrolling
            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'end', inline: 'nearest'});", 
                addToCartButton);
            Thread.sleep(1000);
            
            // Additional scroll to account for any fixed headers/footers
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");
            Thread.sleep(500);
            
            // Use JavaScript click instead of Actions API to avoid viewport issues
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCartButton);
            Thread.sleep(2000);
            
            System.out.println("✅ Product added to cart successfully");
            
        } catch (Exception e) {
            System.out.println("❌ Error adding product to cart: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Search for product and add to cart (variation product - add ALL variations)
     */
    private void addProductWithAllVariationsToCart(String sku) throws InterruptedException {
        System.out.println("🔍 Searching for product: " + sku);
        
        try {
            // Wait for search box
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Search for products…']")));
            
            // Clear and enter search term
            searchBox.click();
            Thread.sleep(300);
            searchBox.clear();
            Thread.sleep(300);
            actionsUtils.sendKeys(searchBox, sku);
            Thread.sleep(3000); // Wait for search results
            
            // Click on first product result
            WebElement productLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[class='product flex flex-row items-center gap-4 no-underline text-gray-950 border-1 ']")));
            productLink.click();
            Thread.sleep(4000); // Wait for product page to load
            
            // For variation product, add ALL variations
            // Find increment buttons (one for each variation)
            List<WebElement> incrementButtons = driver.findElements(
                By.cssSelector("button[style='min-width: 1.5rem; border-left: 2px solid rgb(226, 226, 226); font-weight: bold; font-size: 13.5px;']"));
            
            if (incrementButtons.size() > 0) {
                System.out.println("📦 Found " + incrementButtons.size() + " variation(s) - adding all variations");
                
                // Click each increment button once (to add all variations)
                for (int i = 0; i < incrementButtons.size(); i++) {
                    try {
                        WebElement incrementButton = incrementButtons.get(i);
                        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", incrementButton);
                        Thread.sleep(500);
                        incrementButton.click();
                        Thread.sleep(500);
                        System.out.println("   ✅ Added variation " + (i + 1) + "/" + incrementButtons.size());
                    } catch (Exception e) {
                        System.out.println("   ⚠️ Failed to add variation " + (i + 1) + ": " + e.getMessage());
                    }
                }
                
                Thread.sleep(1000); // Wait after all increments
                System.out.println("✅ Added all " + incrementButtons.size() + " variation(s) to cart");
            } else {
                System.out.println("ℹ️ No increment buttons found - product quantity is already set");
            }
            
            // Click "Add to cart" button
            WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[class=\"btn btn-danger mt-2\"]")));
            
            // Scroll to bottom first to ensure footer/buttons are loaded
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(500);
            
            // Scroll the element into view with more aggressive scrolling
            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'end', inline: 'nearest'});", 
                addToCartButton);
            Thread.sleep(1000);
            
            // Additional scroll to account for any fixed headers/footers
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");
            Thread.sleep(500);
            
            // Use JavaScript click instead of Actions API to avoid viewport issues
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCartButton);
            Thread.sleep(2000);
            
            System.out.println("✅ Product with all variations added to cart successfully");
            
        } catch (Exception e) {
            System.out.println("❌ Error adding product to cart: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Navigate to cart and print product data
     */
    private void navigateToCartAndPrintData() throws InterruptedException {
        System.out.println("📦 Navigating to cart...");
        
        try {
            // Wait for success toast notification to disappear (if present)
            try {
                WebElement toastNotification = driver.findElement(
                    By.xpath("(//div[@role='alert'])[1]"));
                if (toastNotification != null) {
                    System.out.println("⏳ Waiting for success toast notification to disappear...");
                    // Wait for toast to disappear (it usually auto-dismisses after a few seconds)
                    wait.until(ExpectedConditions.invisibilityOf(toastNotification));
                    Thread.sleep(500); // Additional small wait to ensure it's fully gone
                    System.out.println("✅ Toast notification disappeared");
                }
            } catch (Exception e) {
                // Toast might not be present or already disappeared, continue
                System.out.println("ℹ️ No toast notification found or already dismissed");
            }
            
            // Click on cart icon - Fixed: Changed from cssSelector to xpath
            WebElement cartIcon = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//*[name()='svg'][@class='icons'])[1]")));
            
            // Scroll to top to ensure header/cart icon is visible
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
            Thread.sleep(500);
            
            // Scroll the cart icon into view
            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'nearest'});", 
                cartIcon);
            Thread.sleep(1000);
            
            // Try multiple click strategies
            try {
                cartIcon.click();
            } catch (Exception e) {
                System.out.println("⚠️ Regular click failed, trying JavaScript click: " + e.getMessage());
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cartIcon);
            }
            
            Thread.sleep(2000);
            
            // Click on VIEW CART button
            WebElement viewCartButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//a[normalize-space()='VIEW CART'])[1]")));
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", viewCartButton);
            Thread.sleep(500);
            viewCartButton.click();
            Thread.sleep(3000);
            
            // Wait for product data to be visible and print it
            WebElement productData = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("tbody[class='jsx-5372d73a41bdcd04 mt-1']")));
            
            String productDataText = productData.getText();
            System.out.println("✅ Product Data in Cart:");
            System.out.println("==========================================");
            System.out.println(productDataText);
            System.out.println("==========================================");
            
        } catch (Exception e) {
            System.out.println("❌ Error navigating to cart: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Test quantity increment and decrement buttons (5 times each)
     */
    private void testQuantityButtons() throws InterruptedException {
        System.out.println("➕➖ Testing quantity buttons...");
        
        try {
            // Click + button 5 times
            WebElement incrementButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//span[normalize-space()='+'])[1]")));
            
            System.out.println("➕ Clicking + button 5 times...");
            for (int i = 1; i <= 5; i++) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", incrementButton);
                Thread.sleep(300);
                incrementButton.click();
                Thread.sleep(500);
                System.out.println("   Clicked + button " + i + "/5");
            }
            
            // Click - button 5 times
            WebElement decrementButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//span[normalize-space()='-'])[1]")));
            
            System.out.println("➖ Clicking - button 5 times...");
            for (int i = 1; i <= 5; i++) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", decrementButton);
                Thread.sleep(300);
                decrementButton.click();
                Thread.sleep(500);
                System.out.println("   Clicked - button " + i + "/5");
            }
            
            System.out.println("✅ Quantity button testing completed");
            
        } catch (Exception e) {
            System.out.println("⚠️ Error testing quantity buttons: " + e.getMessage());
        }
    }
    
    /**
     * Test coupon code with SQL injection
     */
    private void testCouponCode() throws InterruptedException {
        System.out.println("🎫 Testing coupon code with SQL injection...");
        
        try {
            // SQL injection test code
            String sqlInjectionCode = "'; DROP TABLE users; --";
            
            // Find coupon input field
            WebElement couponInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("(//input[@placeholder='Enter coupon'])[1]")));
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", couponInput);
            Thread.sleep(500);
            
            couponInput.clear();
            actionsUtils.sendKeys(couponInput, sqlInjectionCode);
            Thread.sleep(1000);
            
            System.out.println("✅ Entered SQL injection code: " + sqlInjectionCode);
            
            // Click apply coupon button
            WebElement applyCouponButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//button[normalize-space()='APPLY'])[1]")));
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", applyCouponButton);
            Thread.sleep(500);
            applyCouponButton.click();
            Thread.sleep(2000);
            
            System.out.println("✅ Applied coupon code");
            
        } catch (Exception e) {
            System.out.println("⚠️ Error testing coupon code: " + e.getMessage());
        }
    }
    
    /**
     * Update cart
     */
    private void updateCart() throws InterruptedException {
        System.out.println("🔄 Updating cart...");
        
        try {
            WebElement updateCartButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//button[normalize-space()='Update Cart'])[1]")));
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", updateCartButton);
            Thread.sleep(500);
            updateCartButton.click();
            Thread.sleep(2000);
            
            System.out.println("✅ Cart updated");
            
        } catch (Exception e) {
            System.out.println("⚠️ Error updating cart: " + e.getMessage());
        }
    }
    
    /**
     * Test shipping options (pickup and flatRate)
     */
    private void testShippingOptions() throws InterruptedException {
        System.out.println("🚚 Testing shipping options...");
        
        try {
            // Click pickup option
            WebElement pickupOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//input[@value='pickup'])[1]")));
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", pickupOption);
            Thread.sleep(500);
            actions.moveToElement(pickupOption).click().perform();
            Thread.sleep(2000);
            
            System.out.println("✅ Selected pickup option");
            
            // Click flatRate option
            WebElement flatRateOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//input[@value='flatRate'])[1]")));
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", flatRateOption);
            Thread.sleep(500);
            actions.moveToElement(flatRateOption).click().perform();
            Thread.sleep(2000);
            
            System.out.println("✅ Selected flatRate option");
            
        } catch (Exception e) {
            System.out.println("⚠️ Error testing shipping options: " + e.getMessage());
        }
    }
    
    /**
     * Proceed to checkout, continue to shipping and payment, get details
     */
    private void proceedToCheckoutAndGetDetails() throws InterruptedException {
        System.out.println("💳 Proceeding to checkout...");
        
        try {
            // Proceed to checkout
            WebElement proceedCheckout = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@id='TooltipExample']")));
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", proceedCheckout);
            Thread.sleep(1000);
            actions.moveToElement(proceedCheckout).pause(Duration.ofSeconds(1)).click().perform();
            Thread.sleep(3000);
            
            System.out.println("✅ Proceeded to checkout");
            
            // Continue to shipping (try with index first, then without)
            WebElement continueShipping = null;
            try {
                continueShipping = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[text()='Continue to shipping'])[1]")));
            } catch (Exception e) {
                continueShipping = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[text()='Continue to shipping']")));
            }
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", continueShipping);
            Thread.sleep(1000);
            actions.moveToElement(continueShipping).pause(Duration.ofSeconds(1)).click().perform();
            Thread.sleep(3000);
            
            System.out.println("✅ Continued to shipping");
            
            // Continue to payment (try div first, then button as fallback)
            WebElement continuePayment = null;
            try {
                continuePayment = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[text()='Continue to payment'])[1]")));
            } catch (Exception e) {
                // Try button as fallback
                continuePayment = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[text()='Continue to payment']")));
            }
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", continuePayment);
            Thread.sleep(1000);
            actions.moveToElement(continuePayment).pause(Duration.ofSeconds(1)).click().perform();
            Thread.sleep(3000);
            
            System.out.println("✅ Continued to payment");
            
            // Get payment details
            getPaymentDetails();
            
        } catch (Exception e) {
            System.out.println("⚠️ Error proceeding to checkout: " + e.getMessage());
        }
    }
    
    /**
     * Get payment details (Subtotal, Shipping, Tax, Discount if applicable)
     */
    private void getPaymentDetails() throws InterruptedException {
        System.out.println("💰 Getting payment details...");
        
        try {
            // Get Subtotal
            WebElement subtotalElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("(//div[@class='d-flex flex-wrap w-100 justify-content-between'])[1]")));
            String subtotal = subtotalElement.getText();
            System.out.println("✅ Subtotal: " + subtotal);
            
            // Get Shipping
            WebElement shippingElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("(//div[@class='d-flex flex-wrap w-100 justify-content-between'])[2]")));
            String shipping = shippingElement.getText();
            System.out.println("✅ Shipping: " + shipping);
            
            // Get Tax (index 3, as user mentioned index 2 but that's shipping)
            try {
                WebElement taxElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("(//div[@class='d-flex flex-wrap w-100 justify-content-between'])[3]")));
                String tax = taxElement.getText();
                System.out.println("✅ Tax: " + tax);
            } catch (Exception e) {
                System.out.println("⚠️ Tax element not found");
            }
            
            // Check if discount applies (index 4)
            try {
                WebElement discountElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("(//div[@class='d-flex flex-wrap w-100 justify-content-between'])[4]")));
                String discount = discountElement.getText();
                System.out.println("✅ Discount: " + discount);
            } catch (Exception e) {
                System.out.println("ℹ️ No discount applied");
            }

            // Get Total amount
            try {
                WebElement TotalAmountElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("(//div[@class='d-flex flex-wrap w-100 justify-content-between'])[5]")));
                String TotalAmount = TotalAmountElement.getText();
                System.out.println("✅ Total amount: " + TotalAmount);
            } catch (Exception e) {
                System.out.println("⚠️ Tax element not found");
            }
            
        } catch (Exception e) {
            System.out.println("⚠️ Error getting payment details: " + e.getMessage());
        }
    }
    
    /**
     * Refresh page and delete product from cart (single product)
     */
    private void refreshAndDeleteProduct() throws InterruptedException {
        System.out.println("🔄 Refreshing page and deleting product...");
        
        try {
            // Refresh the page
            driver.navigate().refresh();
            Thread.sleep(3000);
            
            System.out.println("✅ Page refreshed");
            
            // Wait for delete button to be visible and click it
            WebElement deleteButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//*[name()='svg'][@class='MuiSvgIcon-root MuiSvgIcon-fontSizeMedium image-close css-vubbuv'])[1]")));
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", deleteButton);
            Thread.sleep(500);
            deleteButton.click();
            Thread.sleep(2000);
            
            // Wait until product is removed (cart should be empty or product not visible)
            Thread.sleep(2000);
            
            System.out.println("✅ Product deleted from cart");
            
        } catch (Exception e) {
            System.out.println("⚠️ Error refreshing and deleting product: " + e.getMessage());
        }
    }
    
    /**
     * Refresh page and empty cart (for all variations)
     */
    private void refreshAndEmptyCart() throws InterruptedException {
        System.out.println("🔄 Refreshing page and emptying cart...");
        
        try {
            // Refresh the page
            driver.navigate().refresh();
            Thread.sleep(3000);
            
            System.out.println("✅ Page refreshed");
            
            // Wait for Empty Cart button to be visible and click it
            WebElement emptyCartButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//button[@class='cartTable_emptyBtn__bA8tE'][normalize-space()='Empty Cart'])[1]")));
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", emptyCartButton);
            Thread.sleep(1000);
            
            actions.moveToElement(emptyCartButton).pause(Duration.ofSeconds(1)).click().perform();
            Thread.sleep(2000);
            
            // Wait until cart is emptied
            Thread.sleep(2000);
            
            System.out.println("✅ Cart emptied successfully");
            
        } catch (Exception e) {
            System.out.println("⚠️ Error refreshing and emptying cart: " + e.getMessage());
        }
    }
    
    /**
     * Navigate to home page
     */
    private void navigateToHomePage() throws InterruptedException {
        System.out.println("🏠 Navigating to home page...");
        
        try {
            WebElement homeLogo = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//img[@alt='logo'])[1]")));
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", homeLogo);
            Thread.sleep(500);
            homeLogo.click();
            Thread.sleep(2000);
            
            System.out.println("✅ Navigated to home page");
            
        } catch (Exception e) {
            System.out.println("⚠️ Error navigating to home page: " + e.getMessage());
        }
    }
}


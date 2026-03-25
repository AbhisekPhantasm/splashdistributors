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

public class Footer {
    
    protected WebDriver driver;
    WebDriverWait wait;
    private ActionsUtils actionsUtils;
    
    public Footer(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actionsUtils = new ActionsUtils(driver);
        PageFactory.initElements(driver, this);
    }
    
    /**
     * Main method to navigate through all footer elements
     */
    public void navigateAllFooterElements() throws InterruptedException {
        System.out.println("🦶 Starting Footer Navigation...");
        
        // Move to footer and get data
        getFooterData();
        
        // Navigate through all footer links
        navigateFooterLinks();
        
        System.out.println("✅ Footer Navigation Completed!");
    }
    
    /**
     * Move to footer element and get its data
     */
    private void getFooterData() throws InterruptedException {
        System.out.println("📌 Getting Footer Data...");
        
        try {
            WebElement footerElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//footer[contains(@class,'position-relative')]//div[5]")));
            
            // Scroll to footer element
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", footerElement);
            Thread.sleep(1000);
            
            // Get footer data/text
            String footerText = footerElement.getText();
            if (footerText != null && !footerText.isEmpty()) {
                System.out.println("✅ Footer Data Retrieved:");
                System.out.println(footerText);
            } else {
                System.out.println("⚠️ Warning: Footer data is null or empty");
            }
            
        } catch (Exception e) {
            System.out.println("⚠️ Error getting footer data: " + e.getMessage());
        }
    }
    
    /**
     * Navigate through all footer links
     */
    private void navigateFooterLinks() throws InterruptedException {
        System.out.println("📌 Navigating Footer Links...");
        
        // Array of footer links with their xpaths and names
        String[][] footerLinks = {
            {"//a[normalize-space()='Shipping Policy']", "Shipping Policy"},
            {"//a[normalize-space()='Privacy Policy']", "Privacy Policy"},
            {"(//a[normalize-space()='Refund Policy'])[1]", "Refund Policy"},
            {"(//a[normalize-space()='Order Tracking'])[1]", "Order Tracking"},
            {"//a[contains(@href,'/faqs')]", "Faq's"},
            {"//a[normalize-space()='Terms & Conditions']", "Terms and conditions"},
            {"//a[normalize-space()='E-Liquids']", "Eliquid link"},
            {"//a[normalize-space()='Salt Nic']", "Salt Nic link"},
            {"//a[normalize-space()='Disposable']", "Disposable link"},
            {"//a[normalize-space()='Vaporizers']", "Vaporizers link"},
            {"//a[normalize-space()='Batteries']", "Batteries link"},
        };
        
        for (String[] link : footerLinks) {
            try {
                // Wait for the link to be present and clickable
                WebElement linkElement = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath(link[0])));
                
                // Scroll to bottom first to ensure footer is loaded
                ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
                Thread.sleep(500);
                
                // Scroll the element into view with more aggressive scrolling
                // Using 'end' alignment to ensure element is fully visible at bottom
                ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'end', inline: 'nearest'});", 
                    linkElement);
                Thread.sleep(1000);
                
                // Additional scroll to account for any fixed headers/footers
                ((JavascriptExecutor) driver).executeScript(
                    "window.scrollBy(0, -100);");
                Thread.sleep(500);
                
                // Use JavaScript click instead of Actions API to avoid viewport issues
                // JavaScript click works even if element is slightly outside viewport
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", linkElement);
                Thread.sleep(2000);
                
                // Get the page title
                String pageTitle = driver.getTitle();
                if (pageTitle == null || pageTitle.isEmpty()) {
                    System.out.println("⚠️ Warning: Page title is null or empty for " + link[1]);
                } else {
                    System.out.println("✅ Navigated to " + link[1] + " - Title: " + pageTitle);
                }
                
                // Navigate back
                driver.navigate().back();
                Thread.sleep(2000);
                
            } catch (Exception e) {
                System.out.println("⚠️ Error navigating to " + link[1] + ": " + e.getMessage());
                // Try to navigate back if we're on a different page
                try {
                    driver.navigate().back();
                    Thread.sleep(2000);
                } catch (Exception ex) {
                    // Continue to next link
                }
            }
        }
    }
}


package Utils;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.StaleElementReferenceException;

public class ActionsUtils {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    public ActionsUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actions = new Actions(driver);
    }

    // 1️⃣ SendKeys with wait
    public void sendKeys(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    // 2️⃣ Click with wait
    public void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    // New: safeClick - tries normal click, falls back to JS click if intercepted or fails
    public void safeClick(WebElement element) throws org.openqa.selenium.ElementClickInterceptedException, StaleElementReferenceException {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        try {
            element.click();
        } catch (WebDriverException e) {
            try {
                // try to bring element to center and click via JS
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
                Thread.sleep(200);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // 3️⃣ Scroll to element
    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // 4️⃣ Hover over element
    public void hoverOverElement(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        actions.moveToElement(element).perform();
    }

    // 4.1️⃣ Move to one element (hover) then move to another and click it in one action
    public void moveToAndClick(WebElement hoverElement, WebElement targetToClick) throws InterruptedException {
        actions.moveToElement(hoverElement).build().perform();
        Thread.sleep(600);
        actions.moveToElement(targetToClick).click().build().perform();
    }


    // 5️⃣ Scroll by pixels (optional)
    public void scrollBy(int x, int y) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
    }

    // 6️⃣ Double click (optional)
    public void doubleClick(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        actions.doubleClick(element).perform();
    }

    // 7️⃣ Right click (context click) (optional)
    public void rightClick(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        actions.contextClick(element).perform();
    }

    public static void moveToElement(WebElement webElement, WebElement webElement2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'moveToElement'");
    }
    
    /**
     * Takes a simple screenshot of the current viewport (visible area)
     */
    public void takeScreenshot(String filePath) throws IOException {
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
        File destinationFile = new File(filePath);
        
        // Ensure directory exists
        destinationFile.getParentFile().mkdirs();
        
        // Copy screenshot to destination
        FileHandler.copy(sourceFile, destinationFile);
        
        System.out.println("Screenshot saved at: " + destinationFile.getAbsolutePath());
    }
    
    /**
     * Takes a scrollable full-page screenshot by scrolling from top to bottom
     * and stitching multiple screenshots together into one image
     */
    public void takeScrollableScreenshot(String filePath) throws InterruptedException, IOException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        
        // Get original window size
        org.openqa.selenium.Dimension originalSize = driver.manage().window().getSize();
        int viewportHeight = originalSize.getHeight();
        int viewportWidth = originalSize.getWidth();
        
        // Get full page dimensions using JavaScript
        Long pageWidth = (Long) js.executeScript("return Math.max(document.body.scrollWidth, document.body.offsetWidth, document.documentElement.clientWidth, document.documentElement.scrollWidth, document.documentElement.offsetWidth);");
        Long pageHeight = (Long) js.executeScript("return Math.max(document.body.scrollHeight, document.body.offsetHeight, document.documentElement.clientHeight, document.documentElement.scrollHeight, document.documentElement.offsetHeight);");
        
        // Scroll to top first
        js.executeScript("window.scrollTo(0, 0);");
        Thread.sleep(500);
        
        // List to store screenshot images
        List<BufferedImage> screenshots = new ArrayList<>();
        int currentScrollPosition = 0;
        int scrollStep = viewportHeight - 50; // Scroll by viewport height minus overlap to avoid missing content
        
        System.out.println("Starting scrollable screenshot capture...");
        System.out.println("Page dimensions: " + pageWidth + "x" + pageHeight);
        System.out.println("Viewport dimensions: " + viewportWidth + "x" + viewportHeight);
        
        // Scroll and capture screenshots from top to bottom
        while (currentScrollPosition < pageHeight) {
            // Scroll to current position
            js.executeScript("window.scrollTo(0, " + currentScrollPosition + ");");
            Thread.sleep(300); // Wait for page to settle
            
            // Take screenshot
            File tempScreenshot = screenshot.getScreenshotAs(OutputType.FILE);
            BufferedImage image = ImageIO.read(tempScreenshot);
            screenshots.add(image);
            
            System.out.println("Captured screenshot at scroll position: " + currentScrollPosition);
            
            // Move to next scroll position
            currentScrollPosition += scrollStep;
            
            // If we're near the bottom, take one more screenshot at the bottom
            if (currentScrollPosition >= pageHeight - scrollStep) {
                // Scroll to bottom
                js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
                Thread.sleep(300);
                
                // Take final screenshot
                tempScreenshot = screenshot.getScreenshotAs(OutputType.FILE);
                image = ImageIO.read(tempScreenshot);
                screenshots.add(image);
                System.out.println("Captured final screenshot at bottom");
                break;
            }
        }
        
        // Scroll back to top
        js.executeScript("window.scrollTo(0, 0);");
        
        // Combine all screenshots into one image
        if (!screenshots.isEmpty()) {
            System.out.println("Combining " + screenshots.size() + " screenshots...");
            BufferedImage combinedImage = combineImagesVertically(screenshots, viewportWidth);
            
            // Save the combined image
            File destinationFile = new File(filePath);
            destinationFile.getParentFile().mkdirs();
            ImageIO.write(combinedImage, "PNG", destinationFile);
            
            System.out.println("Scrollable screenshot saved at: " + destinationFile.getAbsolutePath());
            System.out.println("Final screenshot dimensions: " + combinedImage.getWidth() + "x" + combinedImage.getHeight());
        } else {
            System.out.println("No screenshots captured!");
        }
    }
    
    /**
     * Combines multiple BufferedImages vertically into one image
     */
    private BufferedImage combineImagesVertically(List<BufferedImage> images, int width) {
        if (images.isEmpty()) {
            return null;
        }
        
        // Calculate total height
        int totalHeight = 0;
        for (BufferedImage img : images) {
            totalHeight += img.getHeight();
        }
        
        // Create new image with combined dimensions
        BufferedImage combined = new BufferedImage(width, totalHeight, BufferedImage.TYPE_INT_RGB);
        java.awt.Graphics2D g = combined.createGraphics();
        
        // Draw each image one below the other
        int currentY = 0;
        for (BufferedImage img : images) {
            g.drawImage(img, 0, currentY, null);
            currentY += img.getHeight();
        }
        
        g.dispose();
        return combined;
    }
}
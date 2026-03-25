package Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportsManager {
    
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    
    /**
     * Initialize Extent Reports
     * @return ExtentReports instance
     */
    public static ExtentReports getInstance() {
        if (extent == null) {
            extent = createInstance();
        }
        return extent;
    }
    
    /**
     * Create ExtentReports instance with configuration
     * @return ExtentReports instance
     */
    private static ExtentReports createInstance() {
        // Create reports directory if it doesn't exist
        String reportPath = System.getProperty("user.dir") + File.separator + "ExtentReports";
        File reportDir = new File(reportPath);
        if (!reportDir.exists()) {
            reportDir.mkdirs();
        }
        
        // Generate report file name with timestamp
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
        String fileName = "ExtentReport_" + dateFormat.format(new Date()) + ".html";
        String fullPath = reportPath + File.separator + fileName;
        
        // Create ExtentSparkReporter
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(fullPath);
        
        // Configure report settings
        sparkReporter.config().setDocumentTitle("Selenium Test Automation Report");
        sparkReporter.config().setReportName("American Distributors LLC Test Report");
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setEncoding("utf-8");
        sparkReporter.config().setTimeStampFormat("MMM dd, yyyy HH:mm:ss");
        
        // Create ExtentReports instance
        ExtentReports extentReport = new ExtentReports();
        extentReport.attachReporter(sparkReporter);
        
        // System information
        extentReport.setSystemInfo("OS", System.getProperty("os.name"));
        extentReport.setSystemInfo("OS Version", System.getProperty("os.version"));
        extentReport.setSystemInfo("Java Version", System.getProperty("java.version"));
        extentReport.setSystemInfo("User Name", System.getProperty("user.name"));
        extentReport.setSystemInfo("Project", "Selenium American Distributors LLC");
        
        return extentReport;
    }
    
    /**
     * Get current test instance
     * @return ExtentTest instance
     */
    public static ExtentTest getTest() {
        return test.get();
    }
    
    /**
     * Set test instance for current thread
     * @param extentTest ExtentTest instance
     */
    public static void setTest(ExtentTest extentTest) {
        test.set(extentTest);
    }
    
    /**
     * Remove test instance from current thread
     */
    public static void removeTest() {
        test.remove();
    }
    
    /**
     * Flush and close ExtentReports
     */
    public static void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
    
    /**
     * Create a new test in the report
     * @param testName Name of the test
     * @return ExtentTest instance
     */
    public static ExtentTest createTest(String testName) {
        ExtentTest extentTest = getInstance().createTest(testName);
        setTest(extentTest);
        return extentTest;
    }
    
    /**
     * Create a new test in the report with description
     * @param testName Name of the test
     * @param description Description of the test
     * @return ExtentTest instance
     */
    public static ExtentTest createTest(String testName, String description) {
        ExtentTest extentTest = getInstance().createTest(testName, description);
        setTest(extentTest);
        return extentTest;
    }
}


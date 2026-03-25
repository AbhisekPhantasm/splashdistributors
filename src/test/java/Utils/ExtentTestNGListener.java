package Utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestNGListener implements ITestListener {
    
    private ExtentTest test;
    
    @Override
    public void onStart(ITestContext context) {
        System.out.println("Extent Reports: Test Suite started - " + context.getName());
    }
    
    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Extent Reports: Test Suite finished - " + context.getName());
        ExtentReportsManager.flush();
    }
    
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String testDescription = result.getMethod().getDescription();
        
        if (testDescription != null && !testDescription.isEmpty()) {
            test = ExtentReportsManager.createTest(testName, testDescription);
        } else {
            test = ExtentReportsManager.createTest(testName);
        }
        
        // Add test class name
        String className = result.getTestClass().getName();
        test.assignCategory(className);
        
        System.out.println("Extent Reports: Test started - " + testName);
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, MarkupHelper.createLabel("Test Case PASSED", ExtentColor.GREEN));
        System.out.println("Extent Reports: Test passed - " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        test.log(Status.FAIL, MarkupHelper.createLabel("Test Case FAILED", ExtentColor.RED));
        test.log(Status.FAIL, "Failure Reason: " + result.getThrowable().getMessage());
        
        // Add stack trace
        if (result.getThrowable() != null) {
            test.fail(result.getThrowable());
        }
        
        System.out.println("Extent Reports: Test failed - " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, MarkupHelper.createLabel("Test Case SKIPPED", ExtentColor.ORANGE));
        if (result.getThrowable() != null) {
            test.log(Status.SKIP, "Skipped Reason: " + result.getThrowable().getMessage());
        }
        System.out.println("Extent Reports: Test skipped - " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // This method is rarely used
    }
}


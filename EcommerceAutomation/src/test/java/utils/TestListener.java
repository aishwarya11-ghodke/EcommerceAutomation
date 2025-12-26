package utils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import base.BaseTest;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("▶ Test Started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("✅ Test Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("❌ Test Failed: " + result.getName());

        Object testClass = result.getInstance();
        WebDriver driver = ((BaseTest) testClass).getDriver();

        String screenshotPath =
                ScreenshotUtil.takeScreenshot(driver, result.getName());

        Reporter.log(
            "<br><b>FAILED TEST SCREENSHOT</b><br>" +
            "<a href='" + screenshotPath + "' target='_blank'>" +
            "<img src='" + screenshotPath +
            "' height='200' width='300'/></a><br>"
        );
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("📊 Test Execution Finished");
    }
}

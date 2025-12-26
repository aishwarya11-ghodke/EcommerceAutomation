package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.ConfigReader;
import utils.ScreenshotUtil;

public class BaseTest {

    protected WebDriver driver;
    public WebDriver getDriver() {
        return driver;
    }  
      
    @BeforeMethod
    public void setup() {

        ChromeOptions options = new ChromeOptions();
       // Disable Chrome password manager popups (browser-level, not web alerts)

        // 🔴 Disable Chrome password manager & security popups
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        options.setExperimentalOption("prefs", prefs);

        // Extra safety
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");

        driver = new ChromeDriver(options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        driver.get(ConfigReader.getProperty("url"));
    }

    
    @AfterMethod
    public void tearDown(ITestResult result) {

        if (ITestResult.FAILURE == result.getStatus()) {

            String screenshotPath =
                ScreenshotUtil.takeScreenshot(driver, result.getName());

            // Attach screenshot to TestNG report
            Reporter.log(
                "<br><b>FAILED TEST SCREENSHOT</b><br>" +
                "<a href='" + screenshotPath + "' target='_blank'>" +
                "<img src='" + screenshotPath +
                "' height='200' width='300'/></a><br>"
            );
        }

        driver.quit();
    }

}

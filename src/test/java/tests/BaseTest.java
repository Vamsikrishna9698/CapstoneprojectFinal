package tests;

import Utils.ConfigReader;
import Utils.DriverFactory;
import Utils.ExtentManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.util.Properties;

public class BaseTest {

    public WebDriver driver;
    protected DriverFactory driverFactory;
    protected ConfigReader configReader;
    protected Properties prop;
    public static ExtentReports extent;
    public static ExtentTest test;

    @BeforeSuite
    public void startReport() {
        extent = ExtentManager.getReportObject();
    }

    @BeforeMethod
    public void setUp() {
        configReader = new ConfigReader();
        prop = configReader.getProperties();
        driverFactory = new DriverFactory();
        driver = driverFactory.initBrowser(prop);
        DriverFactory.getDriver().manage().window().maximize();
        test = extent.createTest(getClass().getSimpleName());
    }

//    @AfterMethod
//    public void tearDown(ITestResult result) {
//        if (result.getStatus() == ITestResult.FAILURE) {
//            test.fail(result.getThrowable());
//        } else if (result.getStatus() == ITestResult.SUCCESS) {
//            test.pass("Test passed");
//        }
//        driver.quit();
//    }
    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());
            ExtentManager.attachFailureScreenshot(
                    test,
                    driver,
                    result.getName()
            );

        } else if (result.getStatus() == ITestResult.SUCCESS) {

            test.pass("Test passed");
        }

        driver.quit();
    }

    @AfterSuite
    public void endReport() {
        extent.flush();
    }
}
package base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.ITestResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import utils.ScreenshotUtil;

public class BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    private static final String BASE_URL = "https://www.saucedemo.com/";
    protected WebDriver driver;
    private String failureScreenshot;

    @BeforeMethod
    public void setUp() {
        initializeDriver();
    }

    public void initializeDriver() {
        String baseUrl = System.getProperty("baseUrl", BASE_URL);
        logger.info("Starting Chrome and opening SauceDemo at {}", baseUrl);
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications", "--no-sandbox", "--disable-dev-shm-usage");
        if (Boolean.parseBoolean(System.getenv().getOrDefault("HEADLESS", "true"))) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
            logger.info("Running the browser in headless mode");
        } else {
            logger.info("Running the browser in visible mode");
        }
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(baseUrl);
        logger.info("The browser is ready on {}", driver.getCurrentUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null && result.getStatus() == ITestResult.FAILURE) {
            try {
                failureScreenshot = ScreenshotUtil.capture(driver, result.getMethod().getMethodName());
                logger.warn("Test '{}' failed; saved a screenshot to {}",
                        result.getMethod().getMethodName(), failureScreenshot);
            } catch (Exception exception) {
                failureScreenshot = null;
                logger.warn("Test '{}' failed, and its screenshot could not be saved",
                        result.getMethod().getMethodName(), exception);
            }
        }
        logger.info("Closing the browser after '{}' (result: {})",
                result.getMethod().getMethodName(), result.getStatus());
        quitDriver();
    }

    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
            logger.info("Browser session closed");
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    public String getFailureScreenshot() {
        return failureScreenshot;
    }
}


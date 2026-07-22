package base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;


public class BaseTest {
    protected WebDriver driver;
    @BeforeMethod
    public void setUp() {
        initializeDriver();
    }

    public void initializeDriver() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {
        quitDriver();
    }

    public void quitDriver() {
        if (driver != null) {

            driver.quit();
        }
    }

    public WebDriver getDriver() {
        return driver;
    }
}


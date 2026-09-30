package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import utils.WaitUtils;

public class LoginPage {
    private static final Logger logger = LoggerFactory.getLogger(LoginPage.class);

    private final WebDriver driver;
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By error = By.cssSelector("h3[data-test='error']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    // =========================
    // Page Actions
    // =========================

    public void enterUsername(String username) {
        WaitUtils.visible(driver, usernameField).clear();
        WaitUtils.visible(driver, usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        WaitUtils.visible(driver, passwordField).clear();
        WaitUtils.visible(driver, passwordField).sendKeys(password);
    }

    public void clickLogin() {
        WaitUtils.clickable(driver, loginButton).click();
    }

    public void login(String username, String password) {
        logger.info("Signing in with the supplied SauceDemo credentials");
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
    

    // =========================
    // Validation Methods
    // =========================

    public String getErrorMessage() {
        String message = WaitUtils.visible(driver, error).getText();
        logger.info("Sign-in was rejected with the message: {}", message);
        return message;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isLoginPageDisplayed() {
        return WaitUtils.visible(driver, loginButton).isDisplayed();
    }
}
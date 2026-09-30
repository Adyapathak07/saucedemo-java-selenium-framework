package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import utils.WaitUtils;

public class NavigationMenu {
    private static final Logger logger = LoggerFactory.getLogger(NavigationMenu.class);
    private final WebDriver driver;
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    public NavigationMenu(WebDriver driver) {
        this.driver = driver;
    }

    public void logout() {
        WaitUtils.click(driver, menuButton);
        WaitUtils.click(driver, logoutLink);
        WaitUtils.visible(driver, By.id("login-button"));
        logger.info("Signed out and returned to the login page");
    }
}

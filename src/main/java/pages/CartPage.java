package pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import utils.WaitUtils;

public class CartPage {
    private static final Logger logger = LoggerFactory.getLogger(CartPage.class);
    private final WebDriver driver;
    private final By title = By.className("title");
    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By continueShoppingButton = By.id("continue-shopping");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isDisplayed() {
        String actualTitle = WaitUtils.visible(driver, title).getText();
        return "Your Cart".equals(actualTitle);
    }

    public List<String> getItemNames() {
        return driver.findElements(itemNames).stream()
                .map(element -> element.getText().trim())
                .collect(Collectors.toList());
    }

    public void continueShopping() {
        WaitUtils.click(driver, continueShoppingButton);
        WaitUtils.urlContains(driver, "inventory.html");
        logger.info("Returned to the products page; items already in the cart were kept");
    }

    public void checkout() {
        WaitUtils.click(driver, checkoutButton);
        WaitUtils.urlContains(driver, "checkout-step-one.html");
        logger.info("Moved from the cart to checkout details");
    }

    public int getItemCount() {
        return driver.findElements(cartItems).size();
    }
}

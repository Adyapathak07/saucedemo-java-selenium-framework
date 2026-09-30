package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import utils.WaitUtils;

public class ProductsPage {
    private static final Logger logger = LoggerFactory.getLogger(ProductsPage.class);

    private final WebDriver driver;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // =========================
    // Locators
    // =========================

    private By pageTitle = By.className("title");

    private By inventoryItems = By.className("inventory_item");

    private By productNames = By.className("inventory_item_name");

    private By productPrices = By.className("inventory_item_price");

    private By cartBadge = By.className("shopping_cart_badge");

    private By sortDropdown = By.className("product_sort_container");

    // =========================
    // Page Verification
    public boolean isProductsPageDisplayed() {
        return "Products".equals(WaitUtils.visible(driver, pageTitle).getText());
    }

    public int getProductCount() {
        int count = driver.findElements(inventoryItems).size();
        logger.info("The products page has {} items available", count);
        return count;
    }

    // Cart Actions
  
    public void addProductToCart(String productName) {
        WebElement card = productCard(productName);
        WebElement addButton = card.findElement(By.cssSelector("button[id^='add-to-cart-']"));
        WaitUtils.click(driver, addButton);
        WaitUtils.visible(driver, cartBadge);
        logger.info("Added '{}' to the cart", productName);
    }

    public void removeProductFromCart(String productName) {
        WebElement card = productCard(productName);
        WebElement removeButton = card.findElement(By.cssSelector("button[id^='remove-']"));
        WaitUtils.click(driver, removeButton);
        card.findElement(By.cssSelector("button[id^='add-to-cart-']"));
        logger.info("Removed '{}' from the cart", productName);
    }

    public int getCartBadgeCount() {

        List<WebElement> badge = driver.findElements(cartBadge);
        return badge.isEmpty() ? 0 : Integer.parseInt(badge.get(0).getText());
    }
    // Product Details
    
    public List<String> getDisplayedProductNames() {

        List<String> names = new ArrayList<>();

        for (WebElement element : driver.findElements(productNames)) {
            names.add(element.getText());
        }

        return names;
    }

    public List<Double> getDisplayedProductPrices() {

        List<Double> prices = new ArrayList<>();

        for (WebElement element : driver.findElements(productPrices)) {

            String price = element.getText().replace("$", "");

            prices.add(Double.parseDouble(price));
        }

        return prices;
    }

    // Sorting
    public void sortProducts(String visibleText) {
        new Select(WaitUtils.visible(driver, sortDropdown)).selectByVisibleText(visibleText);
        logger.info("Sorted the product list using '{}'", visibleText);
    }

    public void openProductDetails(String productName) {
        WebElement card = productCard(productName);
        WaitUtils.click(driver, card.findElement(By.className("inventory_item_name")));
        WaitUtils.urlContains(driver, "inventory-item.html");
        logger.info("Opened the details page for '{}'", productName);
    }

    public void openCart() {
        WaitUtils.click(driver, By.cssSelector("[data-test='shopping-cart-link']"));
        WaitUtils.urlContains(driver, "cart.html");
        logger.info("Opened the shopping cart");
    }

    private WebElement productCard(String productName) {
        By card = By.xpath("//div[contains(@class,'inventory_item')][.//div[normalize-space()='"
                + productName + "']]");
        return WaitUtils.visible(driver, card);
    }

}
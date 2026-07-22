package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage {

    private WebDriver driver;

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
        return driver.findElement(pageTitle).isDisplayed();
    }

    public int getProductCount() {
        return driver.findElements(inventoryItems).size();
    }

    // Cart Actions
  
    public void addProductToCart(String productName) {

    By addButton = By.xpath(
            "//button[@id='add-to-cart-sauce-labs-backpack']");

    driver.findElement(addButton).click();
    }

    public void removeProductFromCart(String productName) {

    By removeButton = By.xpath(
            "//button[@id='remove-sauce-labs-backpack']");

    driver.findElement(removeButton).click();
    }

    public int getCartBadgeCount() {

    List<WebElement> badge = driver.findElements(cartBadge);

    if (badge.isEmpty()) {
        return 0;
    }

    return Integer.parseInt(badge.get(0).getText());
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

        Select select = new Select(driver.findElement(sortDropdown));

        select.selectByVisibleText(visibleText);
    }
}
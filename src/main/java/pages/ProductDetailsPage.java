package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class ProductDetailsPage {
    private final WebDriver driver;
    private final By name = By.className("inventory_details_name");
    private final By description = By.className("inventory_details_desc");
    private final By price = By.className("inventory_details_price");

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getName() {
        return WaitUtils.visible(driver, name).getText();
    }

    public String getDescription() {
        return WaitUtils.visible(driver, description).getText();
    }

    public double getPrice() {
        return Double.parseDouble(WaitUtils.visible(driver, price).getText().replace("$", ""));
    }
}

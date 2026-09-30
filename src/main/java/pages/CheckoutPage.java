package pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import utils.WaitUtils;

public class CheckoutPage {
    private static final Logger logger = LoggerFactory.getLogger(CheckoutPage.class);
    private final WebDriver driver;
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private final By summaryItems = By.className("cart_item");
    private final By summaryItemNames = By.className("inventory_item_name");
    private final By subtotal = By.className("summary_subtotal_label");
    private final By tax = By.className("summary_tax_label");
    private final By total = By.className("summary_total_label");
    private final By finishButton = By.id("finish");
    private final By completeHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterCustomerInformation(String first, String last, String postal) {
        logger.info("Filling in the checkout contact and delivery details");
        WaitUtils.enterText(driver, firstName, first);
        WaitUtils.enterText(driver, lastName, last);
        WaitUtils.enterText(driver, postalCode, postal);
    }

    public void continueToOverview() {
        submitCustomerInformation();
        WaitUtils.urlContains(driver, "checkout-step-two.html");
    }

    public void submitCustomerInformation() {
        WaitUtils.click(driver, continueButton);
        logger.info("Submitted the checkout details for validation");
    }

    public String getErrorMessage() {
        String message = WaitUtils.visible(driver, errorMessage).getText();
        logger.warn("Checkout needs attention: {}", message);
        return message;
    }

    public List<String> getSummaryItemNames() {
        return driver.findElements(summaryItemNames).stream()
                .map(element -> element.getText().trim())
                .collect(Collectors.toList());
    }

    public int getSummaryItemCount() {
        return driver.findElements(summaryItems).size();
    }

    public double getSubtotal() {
        return parseAmount(WaitUtils.visible(driver, subtotal).getText());
    }

    public double getTax() {
        return parseAmount(WaitUtils.visible(driver, tax).getText());
    }

    public double getTotal() {
        return parseAmount(WaitUtils.visible(driver, total).getText());
    }

    public void finishOrder() {
        WaitUtils.click(driver, finishButton);
        logger.info("Placed the order from the checkout overview");
    }

    public String getOrderConfirmation() {
        String confirmation = WaitUtils.visible(driver, completeHeader).getText();
        logger.info("Checkout completed successfully: {}", confirmation);
        return confirmation;
    }

    private double parseAmount(String label) {
        return Double.parseDouble(label.substring(label.lastIndexOf('$') + 1));
    }
}

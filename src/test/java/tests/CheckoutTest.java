package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest {
    private ProductsPage productsPage;

    @BeforeMethod
    public void login() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Test(description = "TC13: complete checkout successfully")
    public void verifySuccessfulCheckout() {
        CheckoutPage checkout = startCheckoutWithBackpack();
        checkout.enterCustomerInformation("Ada", "Lovelace", "12345");
        checkout.continueToOverview();
        checkout.finishOrder();

        Assert.assertEquals(checkout.getOrderConfirmation(), "Thank you for your order!");
    }

    @Test(description = "TC14: checkout rejects empty mandatory fields")
    public void verifyCheckoutWithEmptyMandatoryFields() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.openCart();
        new CartPage(driver).checkout();
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.submitCustomerInformation();

        Assert.assertEquals(checkout.getErrorMessage(), "Error: First Name is required");
    }

    @Test(description = "TC15: order summary item and totals are accurate")
    public void verifyOrderSummaryDetails() {
        CheckoutPage checkout = startCheckoutWithBackpack();
        checkout.enterCustomerInformation("Ada", "Lovelace", "12345");
        checkout.continueToOverview();

        Assert.assertEquals(checkout.getSummaryItemCount(), 1);
        Assert.assertTrue(checkout.getSummaryItemNames().contains("Sauce Labs Backpack"));
        Assert.assertEquals(checkout.getSubtotal(), 29.99, 0.001, "Subtotal should match the selected item.");
        Assert.assertTrue(checkout.getTax() > 0, "Tax should be shown in the summary.");
        Assert.assertEquals(checkout.getTotal(), checkout.getSubtotal() + checkout.getTax(), 0.001,
                "Total should equal subtotal plus tax.");
    }

    private CheckoutPage startCheckoutWithBackpack() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.openCart();
        new CartPage(driver).checkout();
        return new CheckoutPage(driver);
    }
}

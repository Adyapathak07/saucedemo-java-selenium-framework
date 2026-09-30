package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {
    private ProductsPage productsPage;

    @BeforeMethod
    public void login() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Test(description = "TC11: cart page shows the selected product")
    public void verifyCartNavigationAndSelectedProduct() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isDisplayed(), "Cart page is not displayed.");
        Assert.assertEquals(cartPage.getItemCount(), 1, "Cart should contain one selected product.");
        Assert.assertTrue(cartPage.getItemNames().contains("Sauce Labs Backpack"),
                "Selected backpack should be shown in the cart.");
    }

    @Test(description = "TC12: continue shopping returns to products")
    public void verifyContinueShopping() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.openCart();
        new CartPage(driver).continueShopping();

        Assert.assertTrue(new ProductsPage(driver).isProductsPageDisplayed(),
                "Continue shopping should return to the products page.");
        Assert.assertEquals(new ProductsPage(driver).getCartBadgeCount(), 1,
                "The existing cart selection should be retained.");
    }
}

package tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductDetailsPage;
import pages.ProductsPage;

public class ProductTest extends BaseTest {
    private ProductsPage productsPage;

    @BeforeMethod
    public void login() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Test(description = "TC04: product list is displayed after login")
    public void verifyProductListIsDisplayedAfterLogin() {
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), "Products page is not displayed.");
        Assert.assertTrue(productsPage.getProductCount() > 0, "No products are displayed.");
    }

    @Test(description = "TC05: add one product to cart")
    public void verifyAddingSingleProductToCart() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        Assert.assertEquals(productsPage.getCartBadgeCount(), 1, "Cart badge count should be 1.");
    }

    @Test(description = "TC06: add multiple products to cart")
    public void verifyAddingMultipleProductsToCart() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.addProductToCart("Sauce Labs Bike Light");
        Assert.assertEquals(productsPage.getCartBadgeCount(), 2, "Cart badge count should be 2.");
    }

    @Test(description = "TC07: remove a product from the products page")
    public void verifyRemovingProductFromProductsPage() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        Assert.assertEquals(productsPage.getCartBadgeCount(), 1);

        productsPage.removeProductFromCart("Sauce Labs Backpack");
        Assert.assertEquals(productsPage.getCartBadgeCount(), 0,
                "Cart badge should disappear after removing the product.");
    }

    @Test(description = "TC08: verify selected product details")
    public void verifyProductDetailsDisplayedCorrectly() {
        productsPage.openProductDetails("Sauce Labs Backpack");
        ProductDetailsPage detailsPage = new ProductDetailsPage(driver);

        Assert.assertEquals(detailsPage.getName(), "Sauce Labs Backpack");
        Assert.assertFalse(detailsPage.getDescription().trim().isEmpty(), "Product description should be present.");
        Assert.assertEquals(detailsPage.getPrice(), 29.99, 0.001, "Backpack price should match the catalog.");
    }

    @Test(description = "TC09: sort products by name A-Z")
    public void verifySortingAZ() {
        productsPage.sortProducts("Name (A to Z)");
        List<String> actual = productsPage.getDisplayedProductNames();
        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected, "Products are not sorted A-Z.");
    }

    @Test(description = "TC10: sort products by price low-to-high")
    public void verifySortingPriceLowToHigh() {
        productsPage.sortProducts("Price (low to high)");
        List<Double> actual = productsPage.getDisplayedProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected, "Products are not sorted by price.");
    }
}

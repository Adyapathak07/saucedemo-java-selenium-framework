package tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class ProductTest extends BaseTest {

    private LoginPage loginPage;
    private ProductsPage productsPage;

    @BeforeMethod
    public void login() {

        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);

        loginPage.login("standard_user", "secret_sauce");
    }

    // TC05
    @Test(priority = 1)
    public void verifyProductListIsDisplayedAfterLogin() {

        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Products page is not displayed.");

        Assert.assertTrue(productsPage.getProductCount() > 0,
                "No products are displayed.");
    }

    // TC06
    @Test(priority = 2)
    public void verifyAddingSingleProductToCart() {

        productsPage.addProductToCart("Sauce Labs Backpack");

        Assert.assertEquals(productsPage.getCartBadgeCount(), 1,
                "Cart badge count should be 1.");
    }

    // TC07
    @Test(priority = 3)
    public void verifyAddingMultipleProductsToCart() {

        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.addProductToCart("Sauce Labs Bike Light");

        Assert.assertEquals(productsPage.getCartBadgeCount(), 2,
                "Cart badge count should be 2.");
    }

    // TC08
    @Test(priority = 4)
    public void verifyRemovingProductFromProductsPage() {

        productsPage.addProductToCart("Sauce Labs Backpack");

        Assert.assertEquals(productsPage.getCartBadgeCount(), 1);

        productsPage.removeProductFromCart("Sauce Labs Backpack");

        Assert.assertEquals(productsPage.getCartBadgeCount(), 0,
                "Cart badge should disappear after removing the product.");
    }

    // TC09
    @Test(priority = 5)
    public void verifyProductDetailsDisplayedCorrectly() {

        List<String> productNames = productsPage.getDisplayedProductNames();
        List<Double> productPrices = productsPage.getDisplayedProductPrices();

        Assert.assertFalse(productNames.isEmpty(),
                "Product names are not displayed.");

        Assert.assertFalse(productPrices.isEmpty(),
                "Product prices are not displayed.");

        for (String name : productNames) {
            Assert.assertFalse(name.trim().isEmpty(),
                    "Product name is empty.");
        }

        for (Double price : productPrices) {
            Assert.assertTrue(price > 0,
                    "Invalid product price.");
        }
    }

    // TC10
    @Test(priority = 6)
    public void verifySortingAZ() {

        productsPage.sortProducts("Name (A to Z)");

        List<String> actualList = productsPage.getDisplayedProductNames();

        List<String> expectedList = new ArrayList<>(actualList);

        Collections.sort(expectedList);

        Assert.assertEquals(actualList, expectedList,
                "Products are not sorted A-Z.");
    }

    // TC11
    @Test(priority = 7)
    public void verifySortingPriceLowToHigh() {

        productsPage.sortProducts("Price (low to high)");

        List<Double> actualPrices = productsPage.getDisplayedProductPrices();

        List<Double> expectedPrices = new ArrayList<>(actualPrices);

        Collections.sort(expectedPrices);

        Assert.assertEquals(actualPrices, expectedPrices,
                "Products are not sorted by price.");
    }
    
}
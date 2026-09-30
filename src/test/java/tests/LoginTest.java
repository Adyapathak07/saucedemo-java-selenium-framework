package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.NavigationMenu;
import pages.ProductsPage;
import utils.ExcelUtil;

public class LoginTest extends BaseTest {

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() throws IOException {
        return ExcelUtil.getInvalidLoginData();
    }

    @Test(dataProvider = "invalidLoginData", description = "TC01 and TC02: invalid credential combinations")
    public void verifyInvalidLoginCredentials(String caseId, String username, String password,
            String expectedError) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: " + expectedError,
                caseId + " should show the expected authentication error.");
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), caseId + " should remain on the login page.");
    }

    @Test(description = "TC03: successful login and logout")
    public void verifyValidLoginAndLogout() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(loginPage.getCurrentUrl().contains("inventory"),
                "Successful login should navigate to inventory.");
        Assert.assertTrue(new ProductsPage(driver).isProductsPageDisplayed(),
                "The products page should be visible after login.");

        new NavigationMenu(driver).logout();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Logout should return to the login page.");
    }
}

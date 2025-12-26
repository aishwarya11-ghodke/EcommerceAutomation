package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin_AddToCart_Logout_Test() {

        LoginPage login = new LoginPage(driver);
        login.login(
        	    ConfigReader.getProperty("username"),
        	    ConfigReader.getProperty("password")
        	);

        ProductsPage products = new ProductsPage(driver);

        // Validate Products page
        Assert.assertEquals(
        products.getPageTitle(),
                "Products",
                "Products page not displayed"
        );

        // Add product to cart
        products.addProductToCart();
        Assert.assertEquals(
                products.getCartCount(),
                "1",
                "Product not added to cart"
        );

        // Logout
        products.logout();
        Assert.assertTrue(
                driver.getCurrentUrl().contains("saucedemo.com"),
                "Logout failed"
        );
    }
}

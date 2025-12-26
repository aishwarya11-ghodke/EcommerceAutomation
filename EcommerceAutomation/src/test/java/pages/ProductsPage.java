package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By addToCartBtn = By.id("add-to-cart-sauce-labs-backpack");
    private By cartBadge = By.className("shopping_cart_badge");

    private By menuBtn = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getPageTitle() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.className("title"))
        ).getText();
}
    
    public void addProductToCart() {

       
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();

        // ✅ Wait for cart badge after add
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
    }

    public String getCartCount() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(cartBadge)
        ).getText();
    }

  
    public void logout() {


        wait.until(ExpectedConditions.elementToBeClickable(menuBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutLink));
        driver.findElement(logoutLink).click();
    }

}

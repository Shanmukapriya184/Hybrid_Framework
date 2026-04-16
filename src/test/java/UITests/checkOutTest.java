package UITests;

import Base.BaseTest;
import UIpages.Checkoutpage;
import UIpages.Loginpage;
import UIpages.cartPage;
import Utils.utilityMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.awt.*;
import java.util.List;

public class checkOutTest extends BaseTest {
    /*Loginpage loginpage = new Loginpage(driver);
    Checkoutpage checkoutPage= new Checkoutpage(driver);
    cartPage cartPage = new cartPage(driver);
*/

    //scenario 3
    @Test

    public void testCheckoutFunctionality() {
        Loginpage loginpage = new Loginpage(driver);
        Checkoutpage checkoutPage = new Checkoutpage(driver);

        loginpage.login("standard_user", "secret_sauce");
        checkoutPage.clickAddToCartByProductName("Sauce Labs Backpack");
        checkoutPage.clickViewCart();
        checkoutPage.clickCheckOutButton();
        checkoutPage.yourInformationInCheckOut("priya", "kammari", 1234);
        checkoutPage.orderConfirmationFunctionality("finish");

    }

    //scenario 4

    @Test
    public void verifyCheckOutFunctionalityForMultipleProducts() {
        Loginpage loginpage = new Loginpage(driver);
        Checkoutpage checkoutPage = new Checkoutpage(driver);
        cartPage cartPage = new cartPage(driver);

        loginpage.login("standard_user", "secret_sauce");
        checkoutPage.clickAddToCartByProductName("Sauce Labs Backpack");
        checkoutPage.clickAddToCartByProductName("Sauce Labs Bolt T-Shirt");
        checkoutPage.clickAddToCartByProductName("Sauce Labs Bike Light");
        checkoutPage.clickViewCart();

        Assert.assertEquals(cartPage.getCartItemCount(), 3, "Cart item count mismatch");
        System.out.println("Count of Items " + cartPage.getCartItemCount());
        checkoutPage.clickCheckOutButton();
        checkoutPage.yourInformationInCheckOut("priya", "kammari", 1234);
        checkoutPage.orderConfirmationFunctionality("finish");

    }

    //Scenario 5

    @Test

    public void verifyAddAndRemoveItemsFromCartFunctionality(){
        Loginpage loginpage = new Loginpage(driver);
        Checkoutpage checkoutPage = new Checkoutpage(driver);
        cartPage cartPage = new cartPage(driver);

        loginpage.login("standard_user", "secret_sauce");
        checkoutPage.clickAddToCartByProductName("Sauce Labs Backpack");
        checkoutPage.clickAddToCartByProductName("Sauce Labs Bolt T-Shirt");
        checkoutPage.clickAddToCartByProductName("Sauce Labs Bike Light");
        checkoutPage.clickViewCart();

    }
}





package UITests;

import Base.BaseTest;
import UIpages.Checkoutpage;
import UIpages.Loginpage;
import org.testng.annotations.Test;

public class checkOutTest extends BaseTest {
    @Test
    public void testCheckoutFunctionality(){
    Checkoutpage  checkoutPage = new Checkoutpage(driver);
    Loginpage loginpage=new Loginpage(driver);
    loginpage.login("standard_user","secret_sauce");
    checkoutPage.clickAddToCartByProductName("Sauce Labs Backpack");
    checkoutPage.clickViewCart();
    checkoutPage.clickCheckOutButton();
    //checkoutPage.continueToOrder("finish");
    checkoutPage.continueToOrder("Cancel");




}}

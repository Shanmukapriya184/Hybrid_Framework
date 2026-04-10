package UITests;

import Base.BaseTest;
import UIpages.Checkoutpage;
import UIpages.Loginpage;
import org.testng.annotations.Test;

public class checkOutTest extends BaseTest {



   //scenario 3
    @Test

    public void testCheckoutFunctionality(){
        Loginpage loginpage = new Loginpage(driver);
        Checkoutpage checkoutPage= new Checkoutpage(driver);
        loginpage.login("standard_user", "secret_sauce");
        checkoutPage.clickAddToCartByProductName("Sauce Labs Backpack");
        checkoutPage.clickViewCart();
        checkoutPage.clickCheckOutButton();
        checkoutPage.yourInformationInCheckOut("priya", "kammari", 1234);
        checkoutPage.orderConfirmationFunctionality("finish");

    }
}




package UITests;

import Base.BaseTest;
import UIpages.Loginpage;
import Utils.utilityMethods;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;


public class LoginTest extends BaseTest {
    Loginpage loginpage = new Loginpage(driver);
    @Test(priority = 1)
    public void SuccessfulLogin(){

        loginpage.login("visual_user","secret_sauce");
        loginpage.verifyTitleDisplayed();

    }

    @Test
    public void inValidUserLogin(){
        loginpage.login("visual_user1","secret_sauce");
        loginpage.errorMsgDisplayed();


    }


}

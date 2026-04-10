package UITests;

import Base.BaseTest;
import UIpages.Loginpage;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;


public class LoginTest extends BaseTest {


    //Scenario 1
    @Test(priority = 1)
    public void SuccessfulLogin(){
        Loginpage loginpage = new Loginpage(driver);
        loginpage.login("visual_user","secret_sauce");
        Assert.assertTrue(loginpage.isgetTitleDisplayed(), "Title is Displayed");


    }
    //scenario 2
    @Test
    public void inValidUserLogin(){
        Loginpage loginpage = new Loginpage(driver);
        String expErrorMsg="Epic sadface: Username and password do not match any user in this service";
        loginpage.login("visual_user1","secret_sauce");
        String ActualErrorMsg= loginpage.getErrorMsg();
        Assert.assertEquals(ActualErrorMsg,expErrorMsg);



    }


}

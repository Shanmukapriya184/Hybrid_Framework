package UITests;

import Base.BaseTest;
import UIpages.Loginpage;
import UIpages.LogoutPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.testng.Assert.assertTrue;

public class LogoutTest extends BaseTest {

    @Test
    public void testLogoutFunctionality(){
        LogoutPage logoutPage=new LogoutPage(driver);
        Loginpage loginpage=new Loginpage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        loginpage.login("standard_user", "secret_sauce");
        logoutPage.logOutMethod();
    }




}

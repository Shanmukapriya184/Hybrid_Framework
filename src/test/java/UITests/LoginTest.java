package UITests;

import Base.BaseTest;
import Base.ExcelDataProvider;
import UIpages.Loginpage;
import Utils.ExcelUtils;
import Utils.utilityMethods;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

import static org.testng.Assert.assertEquals;


public class LoginTest extends BaseTest {


    //Scenario 1
    @Test(dataProvider = "data", dataProviderClass = ExcelDataProvider.class)
    public void SuccessfulLogin(Map<String, String> data) {
       // ExcelUtils.getExcelData();
        Loginpage loginpage = new Loginpage(driver);
        String username = data.get("username");
        String password = data.get("password");
        System.out.println("user name is " + username);
        System.out.println("password  is " + password);
        loginpage.login(username, password);
        Assert.assertTrue(loginpage.isgetTitleDisplayed());
    }

    //scenario 2
    @Test(dataProvider = "data", dataProviderClass = ExcelDataProvider.class)
    public void inValidUserLogin(Map<String, String> data) {
        Loginpage loginpage = new Loginpage(driver);
        String expErrorMsg = "Epic sadface: Username and password do not match any user in this service";
        String username = data.get("InvalidUsername");
        String password = data.get("Password");
        System.out.println("user name is " + username);
        System.out.println("password  is " + password);
        loginpage.login(username, password);
        String ActualErrorMsg = loginpage.getErrorMsg();
        Assert.assertEquals(ActualErrorMsg, expErrorMsg);


    }


}

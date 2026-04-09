package UIpages;

import Base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class Loginpage extends BasePage{
    public Loginpage(WebDriver driver) {
        super(driver);
    }


    @FindBy(id = "user-name")
    public WebElement username;

    @FindBy(id = "password")
    public WebElement password;

    @FindBy(id = "login-button")
     public WebElement loginButton;

    @FindBy(className = "app_logo")
    public WebElement titleOfSwarLabs;

    @FindBy(className = "svg-inline--fa fa-times fa-w-11 ")
    WebElement errorMsg;


    public void login(String user, String pass) {
        username.sendKeys(user);
        password.sendKeys(pass);
        loginButton.click();
    }
//achieved pom and also encapsulation here


    public void verifyTitleDisplayed(){
        String titleOfSwagPage = titleOfSwarLabs.getText();
        String exceptedSwagTitle="Swag Labs";
        Assert.assertEquals(titleOfSwagPage,exceptedSwagTitle );
    }

    public void errorMsgDisplayed(){
        errorMsg.isDisplayed();

    }
}

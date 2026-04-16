package UIpages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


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

    @FindBy(xpath = "//h3[@data-test=\"error\"]")
    WebElement errorMsg;


    public void login(String Username, String Password) {
        username.sendKeys(Username);
        password.sendKeys(Password);
        loginButton.click();
    }
//achieved pom and also encapsulation here


    public boolean isgetTitleDisplayed() {
        return titleOfSwarLabs.isDisplayed();
    }
    public String getErrorMsg() {

        return errorMsg.getText();
    }
}

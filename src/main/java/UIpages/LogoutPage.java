package UIpages;

import Base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.testng.Assert.assertTrue;

public class LogoutPage extends BasePage {

    public LogoutPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "react-burger-menu-btn")
    public WebElement menu;

    @FindBy(id = "logout_sidebar_link")
    public WebElement logOutButton;

    @FindBy(id = "login-button")
    public WebElement loginButton;

    public void logOutMethod(){
        menu.click();
        logOutButton.click();
        Assert.assertTrue(loginButton.isDisplayed());

    }


}

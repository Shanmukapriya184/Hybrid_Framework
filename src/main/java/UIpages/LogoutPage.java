package UIpages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;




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

    public boolean logOutMethod(){
        menu.click();
        logOutButton.click();
        return loginButton.isDisplayed();

    }


}

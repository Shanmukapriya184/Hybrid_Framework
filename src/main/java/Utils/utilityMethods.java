package Utils;

import UIpages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class utilityMethods extends BasePage {


    public utilityMethods(WebDriver driver) {
        super(driver);
    }

    ExcelUtils excelUtils = new ExcelUtils();
    @FindBy(xpath = "//h2[@data-test='complete-header']")
    WebElement orderConfirmationMsg;


    public static void explicitWait(WebElement element) {
        WebDriverWait wait;
        WebDriver driver = null;
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public boolean verifyThankYouMsgDisplayed(){
        return orderConfirmationMsg.isDisplayed();

    }

    }






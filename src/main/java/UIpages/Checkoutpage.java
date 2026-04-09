package UIpages;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import java.util.StringTokenizer;

public class Checkoutpage extends BasePage {
    public Checkoutpage(WebDriver driver) {
        super(driver);
    }
Loginpage loginpage=new Loginpage(driver);
    @FindBy(xpath = "//*[@id=\"item_2_title_link\"]/div")
    WebElement addToCart5;

    @FindBy(className = "shopping_cart_link")
    public WebElement cartView;

    @FindBy(className = "inventory_item_name")
    WebElement productNameInCart;

    @FindBy(xpath = "//div[@class=\"cart_footer\"]/button[2]")
    WebElement checkOutButton;

    @FindBy(id = "first-name")
    WebElement firstNameInCheckOut;

    @FindBy(id = "last-name")
    WebElement lastNameInCheckOut;

    @FindBy(id = "postal-code")
    WebElement zipOrPostalCode;

    @FindBy(id = "continue")
    WebElement continueButton;

    @FindBy(id = "finish")
    WebElement finishButton;

    @FindBy(id = "cancel")
    WebElement cancelButton;

    @FindBy(xpath = "//h2[text()='Thank you for your order!']")
    WebElement thankYouMsg;

    @FindBy(className = "app_logo")
    public WebElement titleOfSwarLabs;

    public void yourInformationInCheckOut(String firstName, String lastName, int postalCode ){
        firstNameInCheckOut.sendKeys(firstName);
        lastNameInCheckOut.sendKeys(lastName);
        zipOrPostalCode.sendKeys(String.valueOf(postalCode));
        continueButton.click();
    }

    public void clickAddToCartByProductName(String productName) {
        String xpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button[text()='Add to cart']";
        driver.findElement(By.xpath(xpath)).click();

    }

    public void clickViewCart(){
        cartView.click();
    }

    public void clickCheckOutButton(){
        checkOutButton.click();

    }

    public void continueToOrder(String action){

        yourInformationInCheckOut("priya","kammari",1234);

        if(action.equalsIgnoreCase("finish")){
            finishButton.click();

            String actualThankYouMsg = thankYouMsg.getText();
            String expectedMsg = "Thank you for your order!";

            Assert.assertEquals(actualThankYouMsg, expectedMsg);
        }
        else if(action.equalsIgnoreCase("Cancel")){
            cancelButton.click();
            loginpage.verifyTitleDisplayed();
        }
        else{
            System.out.println("Invalid action: " + action);
        }
    }

        }







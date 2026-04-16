package UIpages;

import Utils.utilityMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;


public class Checkoutpage extends BasePage {
    public Checkoutpage(WebDriver driver) {
        super(driver);
    }

    Loginpage loginpage = new Loginpage(driver);
    utilityMethods utilitymethods = new utilityMethods(driver);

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

    @FindBy(xpath = "//button[@id='finish']")
    WebElement finishButton;

    @FindBy(xpath = "//button[@id='cancel']")
    WebElement cancelButton;

    @FindBy(xpath = "//h2[text()='Thank you for your order!']")
    WebElement thankYouMsg;

   /* @FindBy(className = "app_logo")
    public WebElement titleOfSwarLabs;*/

    @FindBy(className = "cart_item")
    WebElement cartItemCount;


    public void yourInformationInCheckOut(String firstName, String lastName, int postalCode) {
        firstNameInCheckOut.sendKeys(firstName);
        lastNameInCheckOut.sendKeys(lastName);
        zipOrPostalCode.sendKeys(String.valueOf(postalCode));
        continueButton.click();
    }
    List<String> addedItems = new ArrayList<>();
    public void clickAddToCartByProductName(String productName) {
        String xpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button[text()='Add to cart']";
        addedItems.add(productName);
        driver.findElement(By.xpath(xpath)).click();

    }

    public void clickViewCart() {
        cartView.click();
    }

    public void clickCheckOutButton() {
        checkOutButton.click();

    }

    public void continueToOrder() {
        finishButton.click();
        utilitymethods.verifyThankYouMsgDisplayed();
    }


    public void cancelOrder() {
        cancelButton.click();
        loginpage.isgetTitleDisplayed();
    }

    public void orderConfirmationFunctionality(String orderAction) {

        if (orderAction.equalsIgnoreCase("finish")) {

            utilityMethods.explicitWait(finishButton);
            finishButton.click();
            utilitymethods.verifyThankYouMsgDisplayed();


        } else if (orderAction.equalsIgnoreCase("Cancel")) {
            cancelButton.click();
            loginpage.isgetTitleDisplayed();
        } else {
            System.out.println("Invalid action: " + orderAction);
        }
    }
}








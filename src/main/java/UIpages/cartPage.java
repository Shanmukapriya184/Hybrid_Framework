package UIpages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class cartPage extends BasePage{

    public cartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(className = "inventory_item_name")
    List<WebElement> cartItems;



    public int getCartItemCount() {
        return cartItems.size();
    }
}

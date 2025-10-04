package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    private final By productTitle = By.className("title");
    private final By firstAddToCart = By.cssSelector(".inventory_item:first-of-type button");
    private final By bag = By.cssSelector(".shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return driver.findElement(productTitle).getText();
    }

    public void addFirstProductToCart() {
        driver.findElement(firstAddToCart).click();
    }
    public void clickBag(){
        driver.findElement(bag).click();
    }
}

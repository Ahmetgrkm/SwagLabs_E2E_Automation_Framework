package stepdefs;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.testng.Assert;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import hooks.Hooks;

public class CheckoutSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private WaitUtils wait;

    @Given("I open the application")
    public void i_open_the_application() {
        String browser = ConfigReader.get("browser");
        driver = DriverFactory.createDriver(browser);
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("baseUrl"));
        wait = new WaitUtils(driver, ConfigReader.getInt("explicitWait"));
        // page nesnelerini oluştur
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
    }

    @When("I login with {string} and {string}")
    public void i_login_with_and(String user, String pass) {
        loginPage.enterUsername(user);
        loginPage.enterPassword(pass);
        loginPage.clickLogin();
    }

    @When("I add first product to cart")
    public void i_add_first_product_to_cart() {
        inventoryPage.addFirstProductToCart();
    }

    @When("I go to cart")
    public void i_go_to_cart() {
        driver.get(driver.getCurrentUrl().replace("/inventory.html", "/cart.html"));
    }

    @When("I begin checkout with firstname {string} lastname {string} postal {string}")
    public void i_begin_checkout_with(String first, String last, String postal) {
        cartPage.clickCheckout();
        // checkout form doldurma (kısa yol: doğrudan url'leri takip eden demo için burada simple approach)
        driver.get(driver.getCurrentUrl().replace("/cart.html", "/checkout-step-one.html"));
        driver.findElement(By.id("first-name")).sendKeys(first);
        driver.findElement(By.id("last-name")).sendKeys(last);
        driver.findElement(By.id("postal-code")).sendKeys(postal);
        driver.findElement(By.id("continue")).click();
    }

    @Then("I should see order overview")
    public void i_should_see_order_overview() {
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"), "Not on overview page");
        DriverFactory.quitDriver();
    }

    @Then("I should see login error")
    public void i_should_see_login_error() {
        String err = loginPage.getErrorMessage();
        Assert.assertTrue(err.length() > 0, "Error message not shown");
        DriverFactory.quitDriver();
    }
}

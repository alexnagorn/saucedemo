package steps;

import drivers.DriverManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CartPage;
import pageObjects.InventoryPage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CartSteps {
    @When("the user adds {string} to the cart")
    public void userAddsProductToCart(String productId) {
        new InventoryPage(DriverManager.getDriver()).addProduct(productId);
    }

    @When("the user opens the cart")
    public void userOpensCart() {
        new InventoryPage(DriverManager.getDriver()).openCart();
    }

    @Then("the cart badge displays {string}")
    public void cartBadgeDisplays(String expectedCount) {
        assertEquals(expectedCount, new InventoryPage(DriverManager.getDriver()).cartItemCount());
    }

    @Then("the cart contains {string}")
    public void cartContains(String productName) {
        assertTrue(new CartPage(DriverManager.getDriver()).productNames().contains(productName));
    }

    @When("the user removes {string} from the cart")
    public void userRemovesProductFromCart(String productId) {
        new CartPage(DriverManager.getDriver()).removeProduct(productId);
    }

    @Then("the cart is empty")
    public void cartIsEmpty() {
        assertTrue(new CartPage(DriverManager.getDriver()).productNames().isEmpty());
    }

    @When("the user continues shopping")
    public void userContinuesShopping() {
        new CartPage(DriverManager.getDriver()).continueShopping();
    }

    @Then("the inventory page is displayed")
    public void inventoryPageIsDisplayed() {
        assertTrue(new InventoryPage(DriverManager.getDriver()).isDisplayed());
    }

    @Then("the cart page is displayed")
    public void cartPageIsDisplayed() {
        assertTrue(new CartPage(DriverManager.getDriver()).isDisplayed());
    }
}

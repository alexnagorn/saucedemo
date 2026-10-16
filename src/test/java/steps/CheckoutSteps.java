package steps;

import drivers.DriverManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CartPage;
import pageObjects.CheckoutPage;

import static org.junit.Assert.assertEquals;

public class CheckoutSteps {
    @When("the user starts checkout")
    public void userStartsCheckout() {
        new CartPage(DriverManager.getDriver()).checkout();
    }

    @When("the user enters checkout information {string} {string} {string}")
    public void userEntersCheckoutInformation(String firstName, String lastName, String postalCode) {
        new CheckoutPage(DriverManager.getDriver()).enterCustomerData(firstName, lastName, postalCode);
    }

    @When("the user continues checkout")
    public void userContinuesCheckout() {
        new CheckoutPage(DriverManager.getDriver()).continueCheckout();
    }

    @When("the user finishes checkout")
    public void userFinishesCheckout() {
        new CheckoutPage(DriverManager.getDriver()).finishCheckout();
    }

    @Then("the checkout completion message is {string}")
    public void checkoutCompletionMessageIs(String expectedMessage) {
        assertEquals(expectedMessage, new CheckoutPage(DriverManager.getDriver()).completionMessage());
    }

    @Then("the checkout error is {string}")
    public void checkoutErrorIs(String expectedMessage) {
        assertEquals(expectedMessage, new CheckoutPage(DriverManager.getDriver()).errorText());
    }

    @When("the user cancels checkout")
    public void userCancelsCheckout() {
        new CheckoutPage(DriverManager.getDriver()).cancelCheckout();
    }
}

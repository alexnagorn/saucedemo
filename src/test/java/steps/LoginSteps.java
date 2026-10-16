package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import services.LoginService;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

// Mapping Gherking to Java
public class LoginSteps {

    LoginService openLoginService = new LoginService();

    @Given("I am on the SauceDemo login page")
    public void iAmOnTheSauceDemoLoginPage() {
        openLoginService.login();
    }

    @When("user can login with valid credentials")
    public void userCanLoginWithValidCredentials() {
        openLoginService.signIn("standard_user", "secret_sauce");
    }

    @Given("the user is logged into SauceDemo")
    public void userIsLoggedIntoSauceDemo() {
        iAmOnTheSauceDemoLoginPage();
        openLoginService.signIn("standard_user", "secret_sauce");
    }

    @When("the user signs in with username {string} and password {string}")
    public void userSignsInWithCredentials(String username, String password) {
        openLoginService.signIn(username, password);
    }

    @Then("user is logged in successfully")
    public void userIsLoggedInSuccessfully() {
        assertTrue("User was not redirected to the inventory page",
                drivers.DriverManager.getDriver().getCurrentUrl().contains("inventory.html"));
    }

    @Then("the user is logged in successfully")
    public void theUserIsLoggedInSuccessfully() {
        userIsLoggedInSuccessfully();
    }

    @When("user can login with invalid credentials")
    public void userCanLoginWithInvalidCredentials() {
        openLoginService.signIn("invalid_user", "secret_sauce");
    }

    @Then("user should see an error message {string}")
    public void userShouldSeeAnErrorMessage(String arg0) {
        assertEquals(arg0, openLoginService.errorMessage());
    }

    @Then("the user should see an error message {string}")
    public void theUserShouldSeeAnErrorMessage(String expectedMessage) {
        userShouldSeeAnErrorMessage(expectedMessage);
    }

    @When("user can login with empty credentials")
    public void userCanLoginWithEmptyCredentials() {
        openLoginService.signIn("", "");
    }

    @When("user can login with locked user credentials")
    public void userCanLoginWithLockedUserCredentials() {
        openLoginService.signIn("locked_out_user", "secret_sauce");
    }
}

package services;

import java.time.Duration;

import drivers.DriverManager;
import pageObjects.LoginPage;

public class LoginService {

    private LoginPage loginPage;

    public void login() {
        DriverManager.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        DriverManager.getDriver().get("https://www.saucedemo.com/");
        loginPage = new LoginPage(DriverManager.getDriver());
    }

    public void signIn(String username, String password) {
        loginPage.login(username, password);
    }

    public String errorMessage() {
        return loginPage.getErrorText();
    }
}

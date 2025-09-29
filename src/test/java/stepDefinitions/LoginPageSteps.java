package stepDefinitions;

import driverFactory.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import lombok.extern.slf4j.Slf4j;
import parabank.pages.LoginPage;
import parabank.utils.LoginCredentials;
import parabank.utils.Utils;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

@Slf4j
public class LoginPageSteps {

    private WebDriver driver;

    private Utils utils;

    private LoginPage loginPage;

    public LoginPageSteps() {
        driver = DriverFactory.getDriver();
        this.utils = new Utils(driver);
        this.loginPage = new LoginPage(driver);
    }

    @And("the user enter valid login details")
    public void userEnterValidLoginDetails() {
        loginPage.userEnterValidLoginDetails();
    }

    @And("the user enter invalid login details")
    public void userEnterInvalidLoginDetails() {
        loginPage.userEnterInvalidLoginDetails();
    }


    @And("the user should be successfully logged in")
    public void userShouldBeSuccessfullyLoggedIn() {
        loginPage.userShouldBeSuccessfullyLoggedIn();
    }

    @And("the user should be successfully logged in with the specific account")
    public void userShouldBeSuccessfullyLoggedInWithTheSpecificAccount() {
        loginPage.userShouldBeSuccessfullyLoggedInWithTheSpecificAccount();
    }


    @And("the user enter the login details for the new account created")
    public void userEnterTheLoginDetailsForTheNewAccountCreated() {
        loginPage.userEnterTheLoginDetailsForTheNewAccountCreated();
    }

    @Then("the user should see a login error message")
    public void theUserShouldSeeALoginErrorMessage() {
        loginPage.theUserShouldSeeALoginErrorMessage();
    }
}

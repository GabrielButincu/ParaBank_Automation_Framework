package stepDefinitions;

import driverFactory.DriverFactory;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import parabank.pages.HomePage;
import parabank.pages.RegistrationPage;
import parabank.utils.Utils;
import org.openqa.selenium.WebDriver;

public class RegistrationPageSteps {


    private WebDriver driver;

    private Utils utils;

    private RegistrationPage registrationPage;

    public RegistrationPageSteps() {
        driver = DriverFactory.getDriver();
        this.utils = new Utils(driver);
        this.registrationPage = new RegistrationPage(driver);
    }

    @Then("the user is sent to the Registration Page")
    public void userIsSentToTheRegistrationPage() {
        utils.checkPageTitle("ParaBank | Register for Free Online Account Access");
        registrationPage.checkThatUserIsOnRegistrationPage();
    }


    @Then("the user enters valid registration details")
    public void userEntersValidRegistrationDetails() {
        registrationPage.userEntersValidRegistrationDetailsRandomGenerated();
    }

    @Then("the user enters invalid registration details")
    public void userEntersInvalidRegistrationDetails() {
        registrationPage.userEntersInvalidRegistrationDetails();

    }

    @Then("the user clicks on REGISTER button from RegistrationPage")
    public void userClicksOnRegisterButtonFromRegistrationPage() {
        registrationPage.userClicksOnRegisterButtonFromRegistrationPage();
    }

    @Then("Then the user should be logged in with message {string}")
    public void userShouldSeeASuccessMessage(String successfulMessage) {
        registrationPage.userShouldSeeASuccessMessage(successfulMessage);
    }

    @Then("the user should see validation errors for invalid input in the password and city fields")
    public void userShouldSeeValidationErrorsForInvalidInputInThePasswordAndCityFields() {
        registrationPage.userShouldSeeValidationErrorsForInvalidInputInThePasswordAndCityFields();
    }

}

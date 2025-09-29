package stepDefinitions;

import driverFactory.DriverFactory;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import parabank.pages.HomePage;
import parabank.pages.LoginPage;
import parabank.pages.RegistrationPage;
import parabank.utils.Utils;
import org.openqa.selenium.WebDriver;

public class HomePageSteps {

    private WebDriver driver;

    private Utils utils;

    private HomePage homePage;

    private RegistrationPage registrationPage;

    private LoginPage loginPage;

    public HomePageSteps() {
        driver = DriverFactory.getDriver();
        utils = new Utils(driver);
        homePage = new HomePage(driver);
        registrationPage = new RegistrationPage(driver);
        loginPage = new LoginPage(driver);

    }


    @When("I should see the homepage title as {string}")
    public void iShouldSeeTheHomepageTitleAs(String expectedTitle) {
        utils.checkPageTitle(expectedTitle);
    }

    @Given("the user is sent to the Google page")
    public void theuserIsSentToTheGooglePage() {
        driver.get("https://www.google.ro/");
    }

    @When("the user clicks on Register button from HomePage")
    public void userClicksOnRegisterButtonFromHomePage() {
        homePage.userClicksOnRegisterButtonFromHomePage();
    }

    @Given("the user is on the HomePage")
    public void userIsOnTheHomePage() {
        utils.checkPageTitle("ParaBank | Welcome | Online Banking");
    }

    @When("the user clicks on LOG IN button")
    public void userClicksOnLogInButton() {
        homePage.userClicksOnLogInButton();
    }

    @Given("the user account is created or already exists")
    public void theUserAccountIsCreatedOrAlreadyExists() {
        loginPage.userEnterTheLoginDetailsForTheNewAccountCreated();
        homePage.userClicksOnLogInButton();

        boolean accountExists = loginPage.userShouldBeSuccessfullyLoggedInTheCorrectAccountJustCreated();

        if (!accountExists) {
            loginPage.userClicksOnLogOutButton();
            homePage.userClicksOnRegisterButtonFromHomePage();
            registrationPage.userEntersValidRegistrationDetailsRandomGenerated();
            registrationPage.userClicksOnRegisterButtonFromRegistrationPage();
            registrationPage.userShouldSeeASuccessMessage("Your account was created successfully. You are now logged in.");
        }
    }

}

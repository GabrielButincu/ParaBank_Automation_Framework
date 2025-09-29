package parabank.pages;

import org.openqa.selenium.By;
import parabank.utils.GeneratedCredentials;
import parabank.utils.LoginCredentials;
import parabank.utils.Utils;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    @FindBy(xpath = "//input[@name='username']")
    private WebElement usernameInput;

    @FindBy(xpath = "//input[@name='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//p[@class='smallText']")
    private WebElement welcomeMessageText;

    @FindBy(xpath = "//a[@href='logout.htm' and text()='Log Out']")
    private WebElement logOutButton;

    private WebDriver driver;

    private Utils utils;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new Utils(driver);
    }

    public void userEnterValidLoginDetails() {
        utils.typeTextIntoElement(usernameInput, LoginCredentials.PARABANK_VALID_USERNAME.toString());
        utils.typeTextIntoElement(passwordInput, LoginCredentials.PARABANK_VALID_PASSWORD.toString());
    }


    public void userShouldBeSuccessfullyLoggedIn() {
        utils.waitForPageToLoad();
        utils.waitForElementToBeDisplayed(welcomeMessageText, 10);
        utils.checkPageTitle("ParaBank | Accounts Overview");

        WebElement overviewSection = driver.findElement(By.id("showOverview"));
        String overviewText = overviewSection.getText().split("\n")[0].trim();
        Assert.assertEquals("Accounts Overview", overviewText);
    }

    public boolean userShouldBeSuccessfullyLoggedInTheCorrectAccountJustCreated() {
        try {
            utils.waitForPageToLoad();
            utils.waitForElementToBeDisplayed(welcomeMessageText, 10);
            utils.checkPageTitle("ParaBank | Accounts Overview");

            String username = GeneratedCredentials.getUsername();
            String expectedWelcomeText = "Welcome " + username + " " + username;
            String actualWelcomeText = welcomeMessageText.getText().trim();

            if (!expectedWelcomeText.equals(actualWelcomeText)) {
                return false;
            }

            WebElement overviewSection = driver.findElement(By.id("showOverview"));
            String overviewText = overviewSection.getText().split("\n")[0].trim();

            return "Accounts Overview".equals(overviewText);

        } catch (Exception e) {
            return false;
        }
    }

    public void userEnterTheLoginDetailsForTheNewAccountCreated() {
        String username = GeneratedCredentials.getUsername();
        String password = GeneratedCredentials.getPassword();

        utils.typeTextIntoElement(usernameInput, username);
        utils.typeTextIntoElement(passwordInput, password);
    }

    public void userEnterInvalidLoginDetails() {
        utils.typeTextIntoElement(usernameInput, LoginCredentials.PARABANK_INVALID_USERNAME.toString());
        utils.typeTextIntoElement(passwordInput, LoginCredentials.PARABANK_INVALID_PASSWORD.toString());
    }

    public void theUserShouldSeeALoginErrorMessage() {
        WebElement errorElement = driver.findElement(By.cssSelector("p.error"));
        String actualMessage = errorElement.getText();
        Assert.assertEquals("Please enter a username and password.", actualMessage);

    }


    public void userClicksOnLogOutButton() {
        utils.clickOnElement(logOutButton);
    }

    public void userShouldBeSuccessfullyLoggedInWithTheSpecificAccount() {
        utils.waitForPageToLoad();
        utils.waitForElementToBeDisplayed(welcomeMessageText, 10);
        utils.checkPageTitle("ParaBank | Accounts Overview");

        String expectedWelcomeText = "Welcome " +
                LoginCredentials.PARABANK_VALID_USERNAME + " " + LoginCredentials.PARABANK_VALID_USERNAME;
        Assert.assertEquals(expectedWelcomeText, welcomeMessageText.getText());

        WebElement overviewSection = driver.findElement(By.id("showOverview"));
        String overviewText = overviewSection.getText().split("\n")[0].trim();
        Assert.assertEquals("Accounts Overview", overviewText);
    }
}

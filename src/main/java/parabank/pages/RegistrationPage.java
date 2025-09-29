package parabank.pages;

import org.openqa.selenium.By;
import parabank.utils.GeneratedCredentials;
import parabank.utils.RegistrationCredentials;
import parabank.utils.Utils;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.Random;
import java.util.UUID;

public class RegistrationPage {

    @FindBy(xpath = "//input[@value='Register']")
    private WebElement registerButton;

    @FindBy(id = "customer.firstName")
    private WebElement firstNameInput;

    @FindBy(id = "customer.lastName")
    private WebElement lastNameInput;

    @FindBy(id = "customer.address.street")
    private WebElement streetAddressInput;

    @FindBy(id = "customer.address.state")
    private WebElement stateInput;

    @FindBy(id = "customer.address.zipCode")
    private WebElement zipCodeInput;

    @FindBy(id = "customer.phoneNumber")
    private WebElement phoneInput;

    @FindBy(id = "customer.ssn")
    private WebElement ssnInput;

    @FindBy(id = "customer.address.city")
    private WebElement cityInput;

    @FindBy(id = "customer.username")
    private WebElement usernameInput;

    @FindBy(id = "customer.password")
    private WebElement passwordInput;

    @FindBy(id = "repeatedPassword")
    private WebElement confirmPasswordInput;

    @FindBy(id = "customerForm")
    private WebElement registrationForm;

    @FindBy(className = "title")
    private WebElement registrationFormTitle;


    private WebDriver driver;

    private Utils utils;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new Utils(driver);
    }


    public void userEntersInvalidRegistrationDetails() {
        String firstName = "user";
        String lastName = "12345";
        String address = "!@#";
        String city = "";
        String state = "123";
        String zipCode = "abcd";
        String phone = "invalidPhone";
        String ssn = "12";
        String username = "user" + System.currentTimeMillis();
        String password = "pass";
        String confirmPassword = "pas";

        utils.typeTextIntoElement(firstNameInput, firstName);
        utils.typeTextIntoElement(lastNameInput, lastName);
        utils.typeTextIntoElement(streetAddressInput, address);
        utils.typeTextIntoElement(cityInput, city);
        utils.typeTextIntoElement(stateInput, state);
        utils.typeTextIntoElement(zipCodeInput, zipCode);
        utils.typeTextIntoElement(phoneInput, phone);
        utils.typeTextIntoElement(ssnInput, ssn);
        utils.typeTextIntoElement(usernameInput, username);
        utils.typeTextIntoElement(passwordInput, password);
        utils.typeTextIntoElement(confirmPasswordInput, confirmPassword);
    }

    public void userClicksOnRegisterButtonFromRegistrationPage() {
        utils.clickOnElement(registerButton);
    }

    public void userShouldSeeASuccessMessage(String successfulMessage) {
        utils.waitForPageToLoad();
        WebElement welcomeTitle = driver.findElement(By.cssSelector("#rightPanel h1.title"));
        WebElement successMessage = driver.findElement(By.xpath("//div[@id='rightPanel']//p"));
        utils.waitForElementToBeDisplayed(successMessage, 10);

        String expectedUsername = GeneratedCredentials.getUsername();
        String actualTitle = welcomeTitle.getText().replace("Welcome ", "");

        System.out.println(expectedUsername);
        System.out.println(actualTitle);

        Assert.assertEquals(
                expectedUsername,
                actualTitle
        );

        Assert.assertEquals(
                successfulMessage,
                successMessage.getText()
        );

    }

    public void userShouldSeeValidationErrorsForInvalidInputInThePasswordAndCityFields() {
        utils.waitForPageToLoad();
        WebElement cityErrorMessage = driver.findElement(By.id("customer.address.city.errors"));
        WebElement confirmPasswordErrorMessage = driver.findElement(By.id("repeatedPassword.errors"));
        Assert.assertEquals("City is required.", cityErrorMessage.getText());
        Assert.assertEquals("Passwords did not match.", confirmPasswordErrorMessage.getText());

    }

    public void userEntersValidRegistrationDetailsRandomGenerated() {
        String firstName = generateRandomString("FN");
        String lastName = generateRandomString("LN");
        String address = generateRandomString("ADDR") + " St.";
        String city = generateRandomString("CITY");
        String state = generateRandomString("ST");
        String zipCode = String.valueOf(10000 + new Random().nextInt(89999));
        String phone = "07" + (1000000 + new Random().nextInt(8999999));
        String ssn = String.valueOf(100000000 + new Random().nextInt(899999999));
        String username = "user" + UUID.randomUUID().toString().substring(0, 8);
        String password = "Password123pass!@#34@" + new Random().nextInt(999999);

        GeneratedCredentials.setUsername(username);
        GeneratedCredentials.setPassword(password);

        utils.typeTextIntoElement(firstNameInput, firstName);
        utils.typeTextIntoElement(lastNameInput, lastName);
        utils.typeTextIntoElement(streetAddressInput, address);
        utils.typeTextIntoElement(cityInput, city);
        utils.typeTextIntoElement(stateInput, state);
        utils.typeTextIntoElement(zipCodeInput, zipCode);
        utils.typeTextIntoElement(phoneInput, phone);
        utils.typeTextIntoElement(ssnInput, ssn);
        utils.typeTextIntoElement(usernameInput, username);
        utils.typeTextIntoElement(passwordInput, password);
        utils.typeTextIntoElement(confirmPasswordInput, password);
    }

    private String generateRandomString(String prefix) {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder(prefix);
        Random rand = new Random();
        for (int i = 0; i < 5; i++) {
            sb.append(letters.charAt(rand.nextInt(letters.length())));
        }
        return sb.toString();
    }


    public void checkThatUserIsOnRegistrationPage() {
        utils.waitForElementToBeDisplayed(registrationForm, 10);
        Assert.assertEquals("Signing up is easy!", registrationFormTitle.getText());
    }

}

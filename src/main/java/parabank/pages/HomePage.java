package parabank.pages;

import parabank.utils.Utils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.Objects;

public class HomePage {

    @FindBy(xpath = "//a[text()='Register']")
    private WebElement registerButton;

    @FindBy(xpath = "//input[@value='Log In']")
    private WebElement loginInButton;

    @FindBy(xpath = "//a[text()='Read More']")
    private WebElement readMoreButton;

    private WebDriver driver;

    private Utils utils;


    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new Utils(driver);
    }


    public void userClicksOnRegisterButtonFromHomePage() {
        utils.clickOnElement(registerButton);
        utils.waitForPageToLoad();

        String expectedUrl = "https://parabank.parasoft.com/parabank/register.htm";
        int attempts = 0;
        int maxAttempts = 3;

        while (attempts < maxAttempts && !Objects.equals(driver.getCurrentUrl(), expectedUrl)) {
            utils.clickOnElement(registerButton);
            utils.waitForPageToLoad();
            attempts++;
        }

        if (!driver.getCurrentUrl().equals(expectedUrl)) {
            throw new RuntimeException("Could not navigate to Register Page after " + maxAttempts + " attempts.");
        }
    }

    public void userClicksOnLogInButton() {
        utils.clickOnElement(loginInButton);
    }

}
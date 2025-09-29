package stepDefinitions;

import driverFactory.DriverFactory;
import io.cucumber.java.en.And;

import org.openqa.selenium.WebDriver;


public class CommonSteps {

    private WebDriver driver;

    public CommonSteps() {
        driver = DriverFactory.getDriver();
    }

    @And("the user waits for {int} seconds")
    public void userWait(int milliseconds) throws InterruptedException {
        int seconds = milliseconds * 1000;
        Thread.sleep(seconds);
    }

}
package steps;

import io.cucumber.java.en.Given;
import pages.HomePage;
import utils.DriverFactory;

import org.openqa.selenium.WebDriver;

public class LoginSteps {

    WebDriver driver = DriverFactory.getDriver();
    HomePage homePage = new HomePage(driver);

    @Given("user is logged into DemoBlaze")
    public void user_is_logged_into_store() throws InterruptedException {

        homePage.openApplication();
        homePage.clickLogin();
        homePage.enterUsername("userrekha");
        homePage.enterPassword("rekha");
        homePage.submitLogin();
        Thread.sleep(2000);
    }
}

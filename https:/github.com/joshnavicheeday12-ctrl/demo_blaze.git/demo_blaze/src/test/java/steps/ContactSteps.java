package steps;

import io.cucumber.java.en.And;
import org.openqa.selenium.WebDriver;
import pages.ContactPage;
import utils.DriverFactory;

public class ContactSteps {

    WebDriver driver = DriverFactory.getDriver();
    ContactPage contactPage = new ContactPage(driver);
    
    static String message = "I have ordered a laptop but the invoice cannot be generated for it";
    
    @And("user contacts the owner")
    public void contactStep() throws InterruptedException {
    	contactPage.contact("rekha@gmail.com","Rekha",message);
    }
}

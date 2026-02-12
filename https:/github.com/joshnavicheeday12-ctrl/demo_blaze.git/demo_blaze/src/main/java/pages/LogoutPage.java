package pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogoutPage {

    WebDriver driver;
    Actions actions;
    WebDriverWait wait;

    private static final Logger logger = LogManager.getLogger(LogoutPage.class);

    By logoutOption = By.xpath("//a[@id='logout2']");

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        logger.info("LogoutPage initialized");
    }

    public void logout() throws InterruptedException {


        logger.info("Clicking Logout option");
        WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(logoutOption));
        logout.click();
        Thread.sleep(3000);

        logger.info("User successfully logged out");
    }
}

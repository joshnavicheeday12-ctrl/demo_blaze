package pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CheckoutPage {

    WebDriver driver;
    Actions actions;
    WebDriverWait wait;
    private static final Logger logger = LogManager.getLogger(CheckoutPage.class);


    By placeOrderdBtn = By.xpath("//button[contains(normalize-space(),'Place Order')]");
    By name = By.xpath("//input[@id='name']");
    By country = By.xpath("//input[@id='country']");
    By city = By.xpath("//input[@id='city']");
    By card = By.xpath("//input[@id='card']");
    By month = By.xpath("//input[@id='month']");
    By year = By.xpath("//input[@id='year']");
    By purchaseBtn = By.xpath("//button[normalize-space()='Purchase']");
    By okBtn = By.xpath("//button[normalize-space()='OK']");
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        logger.info("CheckoutPage initialized");
    }

    public void completeCheckout() throws InterruptedException {

    	driver.findElement(placeOrderdBtn).click();
    	Thread.sleep(1000);
    	driver.findElement(name).sendKeys("Rekha");
    	Thread.sleep(1000);

    	driver.findElement(country).sendKeys("India");
    	Thread.sleep(1000);

    	driver.findElement(city).sendKeys("Hyderabad");
    	Thread.sleep(1000);

    	driver.findElement(card).sendKeys("1234567891011");
    	Thread.sleep(1000);

    	driver.findElement(month).sendKeys("March");
    	Thread.sleep(1000);

    	driver.findElement(year).sendKeys("2026");
        Thread.sleep(1000);

    	
    	driver.findElement(purchaseBtn).click();
        Thread.sleep(2000);
        driver.findElement(okBtn).click();
        Thread.sleep(2000);
    }
}

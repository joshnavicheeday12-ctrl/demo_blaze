package pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ProductPage {

    WebDriver driver;
    Actions actions;

    private static final Logger logger = LogManager.getLogger(ProductPage.class);

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        logger.info("ProductPage initialized");
    }

    By apparelMenu = By.xpath("//a[@id='itemc' and normalize-space()='Monitors']");
    By phoneCategory = By.xpath("//a[contains(normalize-space(),'Phones')]");
    By firstPhone = By.xpath("(//a[contains(normalize-space(),'Samsung galaxy s6')])[1]");
    By sortDropdown = By.id("sort");

    public void hoverOnApparelMenu() {
        logger.info("Hovering on Category menu");
        WebElement menu = driver.findElement(apparelMenu);
        actions.moveToElement(menu)
               .perform();
    }

    public void openPhonesCategory() {
        logger.info("Opening Phones category");
        driver.findElement(phoneCategory).click();
    }

    public void scrollToFirstProductPrice() throws InterruptedException {
        logger.info("Scrolling to first phone");
        WebElement phone = driver.findElement(firstPhone);
        actions.moveToElement(phone)
               .perform();
        phone.click();
        Thread.sleep(2000);
        
    }
    
}

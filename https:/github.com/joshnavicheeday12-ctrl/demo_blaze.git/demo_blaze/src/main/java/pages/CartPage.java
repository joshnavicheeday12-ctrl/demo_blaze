package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CartPage {

    WebDriver driver;
    Actions actions;

    private static final Logger logger = LogManager.getLogger(CartPage.class);

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        logger.info("CartPage initialized");
    }

    By product = By.xpath("//a[contains(@data-id,'120')]");
    By descriptionTab = By.xpath("//a[contains(normalize-space(),'Description')]");
    By addToCart = By.xpath("//a[contains(@class,'btn-success')]");
    By cartLink = By.xpath("//a[@id='cartur']");

    public void addProductToCart() throws InterruptedException {
    	WebElement cartBtn = driver.findElement(addToCart);
        actions.moveToElement(cartBtn)
               .perform();
        cartBtn.click();
        Thread.sleep(2000);
        
        Alert alert = driver.switchTo().alert();
        alert.accept();
        Thread.sleep(1000);
        driver.findElement(cartLink).click();
        Thread.sleep(2000);
    }
}

package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class ContactPage {


    WebDriver driver;
    Actions actions;
    private static final Logger logger = LogManager.getLogger(ContactPage.class);
    
    By contactBtn = By.xpath("//a[normalize-space()='Contact']");
    By contactEmail = By.xpath("//input[@id='recipient-email']");
    By contactName = By.xpath("//input[@id='recipient-name']");
    By contactMessage = By.xpath("//textarea[@id='message-text']");
    By sendMessage = By.xpath("//button[normalize-space()='Send message']");


    public ContactPage(WebDriver driver) {
    	this.driver = driver;
    	
    }
    
    public void contact(String email, String name, String message) throws InterruptedException {
    	driver.findElement(contactBtn).click();
    	Thread.sleep(1000);
    	driver.findElement(contactEmail).sendKeys(email);
    	Thread.sleep(1000);
    	driver.findElement(contactName).sendKeys(name);
    	Thread.sleep(1000);
    	driver.findElement(contactMessage).sendKeys(message);
    	Thread.sleep(1000);
    	driver.findElement(sendMessage).click();
    	Thread.sleep(1000);
    	Alert alert = driver.switchTo().alert();
        alert.accept();
    	Thread.sleep(2000);
    }
    
}

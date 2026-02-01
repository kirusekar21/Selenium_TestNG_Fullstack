package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomepagePage {
	WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js ;
    
    By searchEvent= By.xpath("//div//input[@placeholder='Search events']");
    By eventSelected= By.xpath("//div[contains(@class,'grid')]//div[contains(@class,'w-auto')]");
    By bookNow= By.xpath("//button[contains(@class,'w-full')]//span");
    By sliderPageforselecting=By.xpath("//div[contains(@class,'fixed') and contains(@class,'overflow-y-auto')]");
    By plusBtn=By.xpath(".//button[contains(@class,'w-10') and not(@disabled)]");
    

    
    public HomepagePage(WebDriver driver) {
    	this.driver=driver;
    	this.wait= new WebDriverWait(driver,Duration.ofSeconds(10));
    	this.js=(JavascriptExecutor) driver;
	  }
    
    public void scrollToEvent(){
    	wait.until(ExpectedConditions.visibilityOfElementLocated(searchEvent));
    	WebElement searchBox=driver.findElement(searchEvent);
    	searchBox.sendKeys("Exclusive Screening");
    	searchBox.sendKeys(Keys.ENTER);
    	wait.until(ExpectedConditions.visibilityOfElementLocated(eventSelected)).isDisplayed();
    	driver.findElement(eventSelected).click();
    	wait.until(ExpectedConditions.visibilityOfElementLocated(bookNow)).isDisplayed();
    	WebElement scrollToBook= driver.findElement(bookNow);
    	js.executeScript("arguments[0].scrollIntoView({block:'center'});", scrollToBook);
    	wait.until(ExpectedConditions.elementToBeClickable(bookNow)).click();
    }
  
     
   public void addTicket() {
    wait.until(ExpectedConditions.visibilityOfElementLocated(sliderPageforselecting)).isDisplayed();
 	List<WebElement> cards = driver.findElements(By.xpath("//div[@class='space-y-4']//div[contains(@class,'border')]"));

        for (WebElement card : cards) {
        	String type = card.findElement(By.tagName("h4")).getText();
            System.out.println(card.getText());
            
            if (type.equalsIgnoreCase("SEATER")) {
            	WebElement addPlusTicketCatg = card.findElement(plusBtn);
            	wait.until(ExpectedConditions.elementToBeClickable(addPlusTicketCatg));
                addPlusTicketCatg.click();
                break;
            }
        }
    }
  
   
   
}

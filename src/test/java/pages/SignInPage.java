package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class SignInPage {
	
	    WebDriver driver;
	    WebDriverWait wait;
	    
	    By email= By.id("email");
	    By password=By.id("password");
	    By submitButton= By.xpath("//button[@type='submit']");
	    By homepageLogo =By.xpath("//img[@alt='Logo Large']");
	    
	    
	public SignInPage(WebDriver driver) {
    	this.driver=driver;
    	this.wait= new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
    public void signin() {
    	driver.findElement(email).sendKeys("abc@gmail.com");
    	driver.findElement(password).sendKeys("123");
    	driver.findElement(submitButton).click();
    	
    }
    public boolean logoDisplayed() {
    	return wait.until(ExpectedConditions.visibilityOfElementLocated(homepageLogo)).isDisplayed();
    }
}

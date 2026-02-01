package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUpPage {
	  WebDriver driver;
	  By firstname=By.id("firstName");
	  By lastname=By.id("lastName");
	  By email=By.id("email");
	  By phone= By.id("phone");
	  By password=By.id("password");
	  By confirmpassword=By.id("confirmPassword");
	  By terms= By.id("terms");
	  
    public SignUpPage(WebDriver driver) {
    	this.driver=driver;
    }
    
    public void SignUp() throws InterruptedException {
    	driver.findElement(firstname).sendKeys("firstName");
    	Thread.sleep(1000);
    	driver.findElement(lastname).sendKeys("lastName");
    	Thread.sleep(1000);
    	driver.findElement(email).sendKeys("email");
    	Thread.sleep(1000);
    	driver.findElement(phone).sendKeys("phoneNum");
    	Thread.sleep(1000);
    	driver.findElement(password).sendKeys("password");
    	Thread.sleep(1000);
    	driver.findElement(confirmpassword).sendKeys("confirmPassword");
    	Thread.sleep(1000);
    	driver.findElement(terms).click();
    }
  }

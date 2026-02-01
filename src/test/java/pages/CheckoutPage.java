package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
	WebDriver driver;
	WebDriverWait wait;
	
	By checkoutBtn= By.xpath("//button[contains(text(),'Checkout')]");
	By heading= By.xpath("//h1[text()='Secure Checkout']");
	By payment= By.xpath("//button[contains(@class,'w-full') and contains(@class,'bg-[#E00046]')]");
	By paymentForm= By.xpath("//form[@class='space-y-6']");
	By cardDetails= By.xpath("//div[contains(@class,'bg-white')]//div[@class='StripeElement']");
    By stripeIframe = By.xpath("//iframe[contains(@name,'__privateStripeFrame')]");

//	<form class="space-y-6">
	 public CheckoutPage(WebDriver driver) {
		 this.driver=driver;
		 this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		 
	 }
	 public void checkout() {
		   WebElement checkout=wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn));
		   checkout.click();
	   }
	 public String getHeadingText() {
    	 WebElement headingText=
    			 wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
    	 return headingText.getText();
    }
	 public void clickPayment() {
		 WebElement clickpayment= wait.until(ExpectedConditions.elementToBeClickable(payment));
		 clickpayment.click();
	 }
	 public void cardDetails() {
		 wait.until(ExpectedConditions.elementToBeClickable(paymentForm));
		 driver.findElement(cardDetails).click();
		 wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[contains(@name,'__privateStripeFrame')]")));
//	     driver.switchTo().frame(stripeIframe);
		
         System.out.println(cardDetails);
	 }
}

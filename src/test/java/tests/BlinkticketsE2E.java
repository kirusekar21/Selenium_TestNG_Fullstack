package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import baseTest.BaseTest;
import pages.CheckoutPage;
import pages.HomepagePage;
import pages.SignInPage;
import utils.ConfigReader;

public class BlinkticketsE2E extends BaseTest{
	SignInPage signin;
	HomepagePage homepage;
	CheckoutPage checkout;
	

@Test	
public void signIn(){
	
//	get url
	driver.get(ConfigReader.get("SignInUrl"));
	signin = new SignInPage(driver);
//	login submit and assert
    signin.signin();
	Assert.assertTrue(signin.logoDisplayed(),"Logo not displayed");
//	Homepage 
    homepage= new HomepagePage(driver);
	homepage.scrollToEvent();
	homepage.addTicket();
//	checkout
	checkout=new CheckoutPage(driver);
	checkout.checkout();
	String actualText =checkout.getHeadingText();
	String expectedText ="Secure Checkout";
	Assert.assertEquals(actualText,expectedText);
	checkout.clickPayment();
	checkout.cardDetails();
 }
}
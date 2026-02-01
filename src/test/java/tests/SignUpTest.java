package tests;

import org.testng.annotations.Test;
import baseTest.BaseTest;
import pages.SignUpPage;
import utils.ConfigReader;

public class SignUpTest extends BaseTest{
	 
	SignUpPage signup;
	
@Test 
public void clickSignUp() throws InterruptedException {
	 driver.get(ConfigReader.get("SignUpUrl"));
	 signup=new SignUpPage(driver);
	 signup.SignUp();
  }
}
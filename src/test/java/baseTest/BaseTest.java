package baseTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.ConfigReader;

public class BaseTest {
	
	protected WebDriver driver;
	
	@BeforeMethod
	public void setUp() throws IOException {
//	String url= prop.getProperty("url");
	driver= new ChromeDriver();
	driver.manage().window().maximize();
//    driver.get(ConfigReader.get("baseUrl"));
	}
	
//	@AfterMethod
//	public void tearDown() {
//		if(driver!=null) {
//		driver.close();
//		}
//	}
}

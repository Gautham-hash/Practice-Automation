package org.ictkerala.test.testcases;

import org.ictkerala.test.base.TestBase;
import org.ictkerala.test.pages.AutomationConstants;
import org.ictkerala.test.pages.LoginPage;
import org.ictkerala.test.pages.HomePage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestClass extends TestBase{
	
	
	LoginPage obj;
	HomePage hmObj;
	@BeforeClass
	public void LoginPage() {
		obj=new LoginPage(driver);
	}
	@BeforeClass
	public void HomePage() {
	  hmObj = new HomePage(driver);
	}
	
	@BeforeMethod
	public void browser() {
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	
  @Test
  public void tc001() {
	  obj.setUsername("student");
	  obj.setPassword("Password123");
	  obj.clkbtn();
	  String curl=driver.getCurrentUrl();
	  Assert.assertEquals(curl,AutomationConstants.url);
	  //Assert.assertTrue(driver.getCurrentUrl().contains("/logged-in-successfully/"));
	  WebElement lgout=hmObj.getLogout();
	  Assert.assertTrue(lgout.isDisplayed());
  }
  @Test
  public void tc002() {
	  obj.setUsername("teacher");
	  obj.setPassword("Password");
	  obj.clkbtn();
	  WebElement gterr=obj.getuerror();
	  Assert.assertTrue(gterr.isDisplayed());
	  String errtext=gterr.getText();
	  Assert.assertEquals(errtext,AutomationConstants.ertext);
	 
	  
  }
  
}

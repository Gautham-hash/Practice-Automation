package org.ictkerala.test.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;
	WebDriverWait wait;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		
	}
		
		public void setUsername(String uname){
			WebElement uname1=driver.findElement(By.id("username"));
			uname1.sendKeys(uname);
			
		}
		
		public void setPassword(String passw) {
			WebElement passw1=driver.findElement(By.id("password"));
			passw1.sendKeys(passw);
			
			}
		
		public void clkbtn() {
			WebElement btn=driver.findElement(By.id("submit"));
			btn.click();
		}
		public WebElement getuerror() {
			wait=new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement geterr=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error")));
			return geterr;
		}
	
		public WebElement getuerrorp() {
			wait=new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement geterrp=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error")));
			return geterrp;
		}}
		
		
		


package org.ictkerala.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {
	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}

	public WebElement getLogout() {
		WebElement lgt=driver.findElement(By.linkText("Log out"));
		return lgt;
	}
}

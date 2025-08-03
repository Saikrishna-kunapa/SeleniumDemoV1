package com.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class MegentoWebApplication {
	
	WebDriver driver;

	public MegentoWebApplication(WebDriver driver) {
		this.driver = driver;
	}
	
	 By women = By.xpath("//span[text() = 'Women']");
	
	 By tops = By.xpath(("//a[@id='ui-id-9']"));
	 By tees = By.id("ui-id-13");
	 
	 
	
	 
	 
	 public void moveTo(WebDriver driver) {
		 
		 Actions action = new Actions(driver);
		 action.moveToElement(driver.findElement(women)).perform();
		 action.moveToElement(driver.findElement(tops)).perform();
		 action.moveToElement(driver.findElement(tees)).perform();
		 
	 }

	
	
	
	
	
}

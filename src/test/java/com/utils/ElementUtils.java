package com.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementUtils {

	WebDriver driver;

	public ElementUtils(WebDriver driver) {
		this.driver=  driver;
	}
	
	public void clickOnElement(WebElement element) {
		if(element.isDisplayed())
			element.click();
		
	}
	
	public void enterTextIntoElement(WebElement element,String text) {
		if(element.isDisplayed() &&element.isEnabled()) {
			element.clear();
			element.sendKeys(text);
		}
	}
		
	public String getTextfromElement(WebElement element) {
		String text = "";
		if(element.isDisplayed())
			text = element.getText();
		return text;	
	}
	
	public boolean isElementDisplayed(WebElement element) {
		boolean status = false;
		
		try {
			if(element.isDisplayed())
				status = true;
		}
		catch(Exception e) {
			status = false;
		}
		
		return status;
	}
}

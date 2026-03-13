package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewCompanyRecordPage extends BasePage{

WebDriver driver;
	
	public ViewCompanyRecordPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "(//div[@class='item'][1])[1]")
	private WebElement statusField;
	
	@FindBy(css = "i[class='trash icon']")
	private WebElement deleteOption;
	
	@FindBy(xpath = "//button[text()='Delete']")
	private WebElement deleteButton;
	
	public String getStatus() {
		return elementUtils.getTextfromElement(statusField);
	}
	
	public void clickOnDeleteOption() {
		elementUtils.clickOnElement(deleteOption);
	}
	
	public void clickOnDeleteButton() {
		elementUtils.clickOnElement(deleteButton);
	}
}

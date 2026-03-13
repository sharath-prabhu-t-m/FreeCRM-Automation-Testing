package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EditPage extends BasePage {

	public EditPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "div[name='status']")
	private WebElement statusListBox;
	
	@FindBy(xpath = "//span[text()='Active']")
	private WebElement activeStatus;
	
	@FindBy(xpath = "//button[text()='Save']")
	private WebElement saveButton;
	
	
	
	
	public void clickOnStatusDropdown() {
		elementUtils.clickOnElement(statusListBox);
	}
	
	public void clickOnActiveStatus() {
		elementUtils.clickOnElement(activeStatus);
	}
	
	public void clickOnSaveButton() {
		elementUtils.clickOnElement(saveButton);
	}
	
	

	
}

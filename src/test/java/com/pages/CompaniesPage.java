package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CompaniesPage extends BasePage{

WebDriver driver;
	
	public CompaniesPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "a[href='/companies/new']")
	private WebElement createOption;
	
	@FindBy(xpath = "//tr[1]//i[@class='edit icon']/parent::button")
	private WebElement editOption;
	
	@FindBy(xpath = "//tr[1]//i[@class='trash icon']/parent::button")
	private WebElement deleteOption;

	@FindBy(xpath = "//tr[1]//i[@class='unhide icon']")
	private WebElement viewOption;
	
	@FindBy(xpath = "//button[@class='ui red button']")
	private WebElement deleteButton;
	
	@FindBy(xpath = "//div[@class='ui warning message']//p")
	private WebElement noRecordsFoundText;
	
	public void clickOnCreateOption() {
		elementUtils.clickOnElement(createOption);
	}
	
	public void clickOnEditOption() {
		elementUtils.clickOnElement(editOption);
	}
	
	public void clickOnDeleteOption() {
		elementUtils.clickOnElement(deleteOption);
	}
	
	public void clickOnViewOption() {
		elementUtils.clickOnElement(viewOption);
	}
	
	public void clickOnDeleteButton() {
		elementUtils.clickOnElement(deleteButton);
	}
	
	public String getNoRecordsFoundText() {
		return elementUtils.getTextfromElement(noRecordsFoundText);
	}
}

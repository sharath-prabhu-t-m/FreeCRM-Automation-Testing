package com.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewCompanyPage extends BasePage{

WebDriver driver;
	
	public CreateNewCompanyPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "name")
	private WebElement nameField; 
	
	@FindBy(css = "input[placeholder='Email address']")
	private WebElement emailFieldOne;
	
	@FindBy(xpath = "(//input[@placeholder='Email address'])[2]")
	private WebElement emailFieldTwo;
	
	@FindBy(xpath = "//label[text()='Email']/following-sibling::div//button")
	private WebElement addEmailButton; 
	
	@FindBy(xpath = "//div[@name='status']//i[@class='dropdown icon']")
	private WebElement statusListBox;
	
	@FindBy(xpath = "//div[@name='status'][@role='option'][1]")
	private WebElement newStatusOption;
	
	@FindBy(xpath = "//div[@name='status'][@role='option'][2]")
	private WebElement activeStatusOption;
	
	@FindBy(xpath = "//button[@class='ui linkedin button']")
	private WebElement saveButton;
	
	@FindBy(css = "span[class='inline-error-msg']")
	private WebElement nameFieldErrorMessage;
	

	
	public void enterNameField(String name) {
		elementUtils.enterTextIntoElement(nameField, name);
	}
	
	public void enterEmailFieldOne(String email) {
		elementUtils.enterTextIntoElement(emailFieldOne, email);
	}
	
	public void clickAddEmailButton() {
		elementUtils.clickOnElement(addEmailButton);
	}
	
	public void enterEmailFieldTwo(String email) {
		elementUtils.enterTextIntoElement(emailFieldTwo, email);
	}
	
	public void clickOnStatus() {
		elementUtils.clickOnElement(statusListBox);
	}
	
	public void clickOnActiveStatus() {
		elementUtils.clickOnElement(activeStatusOption);
	}
	
	public void clickOnSave() {
		//elementUtils.clickOnElement(saveButton);
		Actions actions = new Actions(driver);
		actions.moveToElement(newStatusOption).perform();
		actions.click();
	}
	
	public String getErrorMessage() {
		return elementUtils.getTextfromElement(nameFieldErrorMessage);
	}
	
	public void clickOnNewStatus() {
		//elementUtils.clickOnElement(newStatusOption);
		Actions actions = new Actions(driver);
		actions.moveToElement(newStatusOption).perform();
		actions.sendKeys(Keys.ENTER).perform();
	}
	
}

package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RecordCreationSuccessPage extends BasePage {

	public RecordCreationSuccessPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//i[@class='large building red icon']")
	WebElement redBuildingIcon;
	
	@FindBy(xpath = "//i[@class='building icon']")
	private WebElement companiesIcon;
	
	@FindBy(xpath = "(//i[@class='edit icon'])[1]")
	private WebElement editIcon;
	
	@FindBy(xpath = "(//div[text()='Email']/following-sibling::div//div[@class='content'])[1]")
	private WebElement emailFieldOne;
	
	@FindBy(xpath = "(//div[text()='Email']/following-sibling::div//div[@class='content'])[2]")
	private WebElement emailFieldTwo;
	
	
	public boolean isRedBuildingIconDisplayed() {
		return elementUtils.isElementDisplayed(redBuildingIcon);
	}
	
	public void clickOnCompaniesOption() {
		elementUtils.clickOnElement(companiesIcon);
	}
	
	public void clickOnEditOption() {
		elementUtils.clickOnElement(editIcon);
	}
	
	public boolean checkBothEmailsAreDislayed() {
		if(elementUtils.isElementDisplayed(emailFieldOne) && elementUtils.isElementDisplayed(emailFieldTwo))
			return true;
		else
			return false;
	}
	
	public boolean isEmailDisplayed() {
		return elementUtils.isElementDisplayed(emailFieldOne);
	}
}

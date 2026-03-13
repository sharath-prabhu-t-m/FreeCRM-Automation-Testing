package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage{

WebDriver driver;
	
	public HomePage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "i[class='building icon']")
	private WebElement companiesIcon;
	
	@FindBy(xpath = "//span[text()='Companies']")
	private WebElement companiesOption;
	
	public void clickOnCompaniesOption() {
		elementUtils.clickOnElement(companiesOption);
	}
}

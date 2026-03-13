package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "email")
	private WebElement emailField; 
	
	@FindBy(name = "password")
	private WebElement passwordField; 
	
	@FindBy(xpath = "//div[text()='Login']")
	private WebElement loginButton;
	
	public void enterEmail(String email) {
		elementUtils.enterTextIntoElement(emailField, email);
	}
	
	public void enterPassword(String password) {
		elementUtils.enterTextIntoElement(passwordField, password);
	}
	
	public void clickOnLoginButton() {
		elementUtils.clickOnElement(loginButton);
	}
}

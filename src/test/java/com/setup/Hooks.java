package com.setup;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.pages.CompaniesPage;
import com.pages.CreateNewCompanyPage;
import com.pages.EditPage;
import com.pages.HomePage;
import com.pages.LandingPage;
import com.pages.LoginPage;
import com.pages.RecordCreationSuccessPage;
import com.pages.ViewCompanyRecordPage;
import com.parameter.ExcelReader;

public class Hooks extends SetupDriver{
	
	public CompaniesPage companiesPage;
	public CreateNewCompanyPage createNewCompanyPage;
	public HomePage homePage;
	public LandingPage landingPage;
	public LoginPage loginPage;
	public ViewCompanyRecordPage viewCompanyRecordPage;
	public RecordCreationSuccessPage recordCreationSuccessPage;
	public EditPage editPage;
	
	@BeforeMethod(alwaysRun = true)
	public void setup() {
		driver = openApplication();
		landingPage = new LandingPage(driver);
		landingPage.clickOnLoginButton();
		
		loginPage = new LoginPage(driver);
		loginPage.enterEmail(ExcelReader.getCellData("Details", 2, 1));
		loginPage.enterPassword(ExcelReader.getCellData("Details", 2, 2));
		loginPage.clickOnLoginButton();
		
		homePage = new HomePage(driver);
		homePage.clickOnCompaniesOption();
	}
	
	@AfterMethod
	public void closure(){
		//driver.quit();
	}
}

package com.test;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.CompaniesPage;
import com.pages.CreateNewCompanyPage;
import com.pages.EditPage;
import com.pages.RecordCreationSuccessPage;
import com.pages.ViewCompanyRecordPage;
import com.parameter.DataProviders;
import com.parameter.ExcelReader;
import com.setup.Hooks;

public class Companies extends Hooks {

	@Test(priority=2)
	public void CreateRecordWithOnlyMandatoryField() {
		companiesPage = new CompaniesPage(driver);
		companiesPage.clickOnCreateOption();
		
		createNewCompanyPage = new CreateNewCompanyPage(driver);
		//createNewCompanyPage.enterNameField(ExcelReader.getCellData("Details", 2, 3));
		createNewCompanyPage.enterNameField(ExcelReader.getValueByKey("Details", "Name"));
		createNewCompanyPage.clickOnSave();
		
		recordCreationSuccessPage = new RecordCreationSuccessPage(driver);
		Assert.assertTrue(recordCreationSuccessPage.isRedBuildingIconDisplayed());
		driver.navigate().back();
		driver.navigate().back();

		companiesPage = new CompaniesPage(driver);
		companiesPage.clickOnDeleteOption();
		companiesPage.clickOnDeleteButton();
	}
	
//	@Test(priority=1,dataProvider="companyNameSupplier",dataProviderClass=DataProviders.class)
//	public void CreateRecordWithOnlyMandatoryField(String name) {
//		companiesPage = new CompaniesPage(driver);
//		companiesPage.clickOnCreateOption();
//		
//		createNewCompanyPage = new CreateNewCompanyPage(driver);
//		createNewCompanyPage.enterNameField(name);
//		createNewCompanyPage.clickOnSave();
//		
//		recordCreationSuccessPage = new RecordCreationSuccessPage(driver);
//		Assert.assertTrue(recordCreationSuccessPage.isRedBuildingIconDisplayed());
//		driver.navigate().back();
//		driver.navigate().back();
//
//		companiesPage = new CompaniesPage(driver);
//		companiesPage.clickOnDeleteOption();
//		companiesPage.clickOnDeleteButton();
//	}
	
	@Test(priority=3)
	public void CreateRecordWithEmptyMandatoryField() {
		companiesPage = new CompaniesPage(driver);
		companiesPage.clickOnCreateOption();
		
		createNewCompanyPage = new CreateNewCompanyPage(driver);
		createNewCompanyPage.clickOnSave();
		
		Assert.assertEquals(createNewCompanyPage.getErrorMessage(),"The field Name is required.");
	}
	
	@Test(priority=1)
	public void VerifyDeleteRecordOption() throws InterruptedException  {
		companiesPage = new CompaniesPage(driver);
		companiesPage.clickOnCreateOption();
		
		createNewCompanyPage = new CreateNewCompanyPage(driver);
		createNewCompanyPage.enterNameField(ExcelReader.getValueByKey("Details", "Name"));
		createNewCompanyPage.clickOnSave();
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		Thread.sleep(1000);
		driver.navigate().back();
		driver.navigate().back();

		companiesPage = new CompaniesPage(driver);
		companiesPage.clickOnDeleteOption();
		companiesPage.clickOnDeleteButton();
		
		
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		Thread.sleep(1000);
		Assert.assertEquals(companiesPage.getNoRecordsFoundText(), "No records found");
	}
	
	
	@Test(priority=4)
	public void VerifyEditStatusToActive() throws InterruptedException {
		companiesPage = new CompaniesPage(driver);
		companiesPage.clickOnCreateOption();
		
		createNewCompanyPage = new CreateNewCompanyPage(driver);
		createNewCompanyPage.enterNameField(ExcelReader.getValueByKey("Details", "Name"));
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
		createNewCompanyPage.clickOnStatus();
		createNewCompanyPage.clickOnNewStatus();
		createNewCompanyPage.clickOnSave();
		
//		recordCreationSuccessPage = new RecordCreationSuccessPage(driver);
//		recordCreationSuccessPage.clickOnEditOption();
		
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		Thread.sleep(1000);
		driver.navigate().back();
		driver.navigate().back();

		Thread.sleep(1000);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		companiesPage = new CompaniesPage(driver);
		companiesPage.clickOnEditOption();
		
		editPage = new EditPage(driver);
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
		editPage.clickOnStatusDropdown();
		editPage.clickOnActiveStatus();
		
		editPage.clickOnSaveButton();
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		Thread.sleep(1000);
		driver.navigate().back();
		driver.navigate().back();
		
		companiesPage = new CompaniesPage(driver);
		companiesPage.clickOnViewOption();
		
		viewCompanyRecordPage = new ViewCompanyRecordPage(driver);
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Assert.assertEquals(viewCompanyRecordPage.getStatus(), "Active");	
		viewCompanyRecordPage.clickOnDeleteOption();
		viewCompanyRecordPage.clickOnDeleteButton();	
	}
	
	@Test(priority=5)
	public void VerifyMultipleEmailEntry() {
		companiesPage = new CompaniesPage(driver);
		companiesPage.clickOnCreateOption();
		
		createNewCompanyPage = new CreateNewCompanyPage(driver);
		createNewCompanyPage.enterNameField(ExcelReader.getValueByKey("Details", "Name"));
		createNewCompanyPage.enterEmailFieldOne(ExcelReader.getValueByKey("Details", "Valid Email 1"));
		createNewCompanyPage.clickAddEmailButton();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		createNewCompanyPage.enterEmailFieldTwo(ExcelReader.getValueByKey("Details", "Valid Email 2"));		
		createNewCompanyPage.clickOnSave();
		
		recordCreationSuccessPage = new RecordCreationSuccessPage(driver);
		Assert.assertTrue(recordCreationSuccessPage.checkBothEmailsAreDislayed());
		
		driver.navigate().back();
		driver.navigate().back();

		companiesPage = new CompaniesPage(driver);
		companiesPage.clickOnDeleteOption();
		companiesPage.clickOnDeleteButton();
	}
	
	@Test(priority=6)
	public void VerifyRecordCreationWithInvalidEmailEntry() throws InterruptedException {
		companiesPage = new CompaniesPage(driver);
		companiesPage.clickOnCreateOption();
		
		createNewCompanyPage = new CreateNewCompanyPage(driver);
		createNewCompanyPage.enterNameField(ExcelReader.getValueByKey("Details", "Name"));
		createNewCompanyPage.enterEmailFieldOne(ExcelReader.getValueByKey("Details", "Invalid Email"));
			
		createNewCompanyPage.clickOnSave();
		
		recordCreationSuccessPage = new RecordCreationSuccessPage(driver);
		Assert.assertFalse(recordCreationSuccessPage.isEmailDisplayed());
		
		Thread.sleep(1000);
		driver.navigate().back();
		driver.navigate().back();

		companiesPage = new CompaniesPage(driver);
		companiesPage.clickOnDeleteOption();
		companiesPage.clickOnDeleteButton();
	}
}

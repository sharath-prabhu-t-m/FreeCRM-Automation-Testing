package com.parameter;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "companyNameSupplier")
	public Object[] supplyCompanyName() {
		
		Object[] data = {"Capgemini","Cognizant","Infosys"};
		return data;
	}
	
}

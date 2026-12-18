package testCases;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC_002_LoginDDT extends BaseClass{
	
	@Test(dataProvider="dp",dataProviderClass=BaseClass.class)
	
	void customerLogin(String email,String pass)
	{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmailAddress(email);
		lp.setPassword(pass);
		lp.clickLoginButton();
	}

}

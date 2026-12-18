package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC_002_Login extends BaseClass{
	
	@Test
	
	void customerLogin()
	{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmailAddress(prop.getProperty("email"));
		lp.setPassword(prop.getProperty("pass"));
		lp.clickLoginButton();
	}

}

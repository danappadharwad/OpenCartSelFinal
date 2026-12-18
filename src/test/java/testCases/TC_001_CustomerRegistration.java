package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC_001_CustomerRegistration extends BaseClass{
	
	@Test
	void customerRegistration()
	{
		logger.info("*** TC_001 Customer registration started ***");
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegister();
		
		RegisterPage reg=new RegisterPage(driver);
		reg.setfirstName(randomAlphabetic());
		reg.setlastName(randomAlphabetic());
		reg.seteamil(randomAlphabetic()+"@gmail.com");
		reg.settelephone(randomNumeric());
		String password=randomAlphaNumeric();
		reg.setpassword(password);
		reg.setcnfPassword(password);
		reg.clickNewsLetter();
		reg.clickprivacyPolicy();
		reg.clickContinueButton();
		logger.info("*** TC_001 Customer registration completed ***");
	}

}

package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {
	
	public RegisterPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']") WebElement firstName ;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement lastName ;
	@FindBy(xpath="//input[@id='input-email']") WebElement eamil;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement telephone;
	@FindBy(xpath="//input[@id='input-password']") WebElement password;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement cnfPassword;
	@FindBy(xpath="//input[@value='0']") WebElement newsLetter;
	@FindBy(xpath="//input[@name='agree']") WebElement privacyPolicy;
	@FindBy(xpath="//input[@value='Continue']") WebElement continueButton;
	
	public void setfirstName (String fName )
	{
		firstName.sendKeys(fName);
	}
	public void setlastName (String lName)
	{
		lastName.sendKeys(lName);
	}
	public void seteamil (String email)
	{
		eamil.sendKeys(email);
	}
	public void settelephone (String  tele)
	{
		telephone.sendKeys(tele);
	}
	public void setpassword (String pass )
	{
		password.sendKeys(pass);
	}
	public void setcnfPassword (String cnfPass )
	{
		cnfPassword.sendKeys(cnfPass);
	}
	
	public void clickNewsLetter()
	{
		newsLetter.click();
	}
	public void clickprivacyPolicy()
	{
		privacyPolicy.click();
	}
	public void clickContinueButton()
	{
		continueButton.click();
	}
}

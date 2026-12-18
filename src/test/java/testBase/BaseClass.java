package testBase;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;



import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;

public class BaseClass {
	
	public WebDriver driver;
	public Properties prop;
	public Logger logger;
	
	@Parameters({"os","browser"})
	@BeforeClass
	
	public void openApp(String os,String br) throws IOException
	{
		FileInputStream fi=new FileInputStream(".\\src\\test\\resources\\config.properties");
		prop=new Properties();
		prop.load(fi);
		
		logger=LogManager.getLogger(this.getClass());
		
		if(prop.getProperty("execution_env").equals("remote"))
		{
			DesiredCapabilities cap=new DesiredCapabilities();
			if(os.equalsIgnoreCase("windows"))
			{
				cap.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("mac"))
			{
				cap.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("invalid os");
			}
			
			switch(br)
			{
			case "chrome":cap.setBrowserName("chrome");;break;
			case "edge":cap.setBrowserName("MicrosoftEdge");;break;
			default:System.out.println("invalid browser");return;
			}
			
			driver=new RemoteWebDriver(new URL("http://10.107.10.226:4444/wd/hub"),cap);
		}
		
		if(prop.getProperty("execution_env").equals("local"))
		{
			switch(br)
			{
			case "chrome":driver=new ChromeDriver();break;
			case "edge":driver=new EdgeDriver();break;
			default:System.out.println("invalid browser");return;
			}
		}
				
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(prop.getProperty("appUrl"));
	}
	
	@AfterClass
	
	public void teardown()
	{
		driver.close();
	}

	public String randomAlphabetic()
	{
		String randomAlpha=RandomStringUtils.randomAlphabetic(6);
		return randomAlpha;
	}
	
	public String randomNumeric()
	{
		String randomNumber=RandomStringUtils.randomNumeric(10);
		return randomNumber;
	}
	public String randomAlphaNumeric()
	{
		String randomAlpha=RandomStringUtils.randomAlphabetic(6);
		String randomNumber=RandomStringUtils.randomNumeric(4);
		String randomAlphaNumber=randomAlpha+"@"+randomNumber;
		return randomAlphaNumber;
	}
	
	@DataProvider(name="dp")
	public Object login()
	{
		Object[][] loginData= {
								{"frtghhhj","rggtty"},
								{"gthjk","utded"},
								{"dasnny@gmail.com","danny@123"}
							};
		return loginData;
	}
}

package utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener{

	public ExtentSparkReporter sparkReporter; //UI of report
	public ExtentReports extent; //populate common info in the report
	public ExtentTest test; // creating testcase entries in the report and update status of the test methods

	public void onStart(ITestContext context) 
	{
	sparkReporter=new ExtentSparkReporter(System.getProperty("user.dir")+ "\\reports\\myReportDan.html");//location to save report
	sparkReporter.config().setDocumentTitle("Automation Report"); //title of report
	sparkReporter.config().setReportName("Functional Testing"); //name of report
	sparkReporter.config().setTheme(Theme.DARK); //theme of report

	extent=new ExtentReports();
	extent.attachReporter(sparkReporter);

	extent.setSystemInfo("Computer Name","Local host");
	extent.setSystemInfo("Environment","QA");
	extent.setSystemInfo("Tester Name","Danappa");
	extent.setSystemInfo("OS","windows 11");
	extent.setSystemInfo("Browser","Chrome");

	}

	public void onTestSuccess(ITestResult result) 
	{
	test=extent.createTest(result.getName()); //create a new entry in the report
	test.log(Status.PASS,"Test case passed is:"+result.getName()); //update status pass/fail/skip

	}
	
	public void onTestFailure(ITestResult result) 
	{
	test=extent.createTest(result.getName()); //create a new entry in the report
	test.log(Status.FAIL,"Test case failed is:"+result.getName()); //update status pass/fail/skip
	test.log(Status.FAIL,"Test case failed cause is:"+result.getThrowable());

	}

	public void onTestSkipped(ITestResult result) 
	{
	test=extent.createTest(result.getName()); //create a new entry in the report
	test.log(Status.SKIP,"Test case skipped is:"+result.getName()); //update status pass/fail/skip
	}

	public void onFinish(ITestContext context) 
	{
	 extent.flush(); 
	}



}

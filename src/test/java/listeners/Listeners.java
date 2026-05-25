package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Listeners implements ITestListener {
	
	   ExtentReports extent;
	   ExtentTest test;
	   
	   public void onStart(ITestContext context) {
		   ExtentSparkReporter spark = new ExtentSparkReporter(System.getProperty("user.dir")+ "/target//reports/myReport.html");
		   
		   spark.config().setDocumentTitle("Automating");
		   spark.config().setReportName("Web testing");
		   spark.config().setTheme(Theme.DARK);
		   
		   extent = new ExtentReports();
		   extent.attachReporter(spark);
		   
		   extent.setSystemInfo("Platform", "Android/iOS");
		   extent.setSystemInfo("Env", "QA");
		   extent.setSystemInfo("Tester", "Tejeswar");
		   extent.setSystemInfo("Browser", "chrome");

	   }
	   
	   
	   public void onTestStart(ITestResult result) {
		   test = extent.createTest(result.getName());
	   }
	   
	   
	   public void onTestSuccess(ITestResult result) {
		 test.pass("Test passed");   
	   }
	   
	   
	   public void onTestFailure(ITestResult result) {
		  test.fail("Test failed");
		  test.fail(result.getThrowable());
	   }
	   
	   
	   public void onTestSkipped(ITestResult result) {
		   test.skip("Test skipped");
	   }
	   
	   public void onFinish(ITestContext context) {
		   extent.flush();
	   }
	   

}

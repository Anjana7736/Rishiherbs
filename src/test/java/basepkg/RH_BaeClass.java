package basepkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkg.RH_CartPage;
import pagepkg.RH_HomePage;
import pagepkg.RH_LoginPage;

public class RH_BaeClass {
	public static WebDriver driver;
    public static RH_LoginPage login;
    public static RH_HomePage home;
    public static RH_CartPage  cart;
   
    public static ExtentSparkReporter reporter;
    public static ExtentTest test;
    public static ExtentReports extent;
   
    @BeforeTest
    public void setUp()
    {
    	reporter=new ExtentSparkReporter("./Reports/Task2report.html");
    	reporter.config().setDocumentTitle("Automation");
    	reporter.config().setReportName("Functional Testing");
    	reporter.config().setTheme(Theme.DARK);
    	extent=new ExtentReports();
    	extent.attachReporter(reporter);
    	extent.setSystemInfo("Hostname", "Localhost");
    	extent.setSystemInfo("Os", "Window11");
    	extent.setSystemInfo("Tester Name", "Angel");
    	extent.setSystemInfo("Browser Name", "Chrome");
   
    	driver=new ChromeDriver();
    	driver.get("https://rishiherbalindia.linker.store/");
    	driver.manage().window().maximize();
    	driver.manage().deleteAllCookies();
    }
    
    @BeforeMethod
    public void bfmthd()
    {
    	login =new RH_LoginPage(driver);
    	home=new RH_HomePage(driver);
    	cart=new RH_CartPage(driver);
    }
    
    @AfterTest
    public void teardown()
    {
    	extent.flush();   	
    }
    @AfterMethod
    public void BrowserClose(ITestResult result) throws IOException
    {
    	if(result.getStatus()==ITestResult.FAILURE)
    	{
    		test.log(Status.FAIL, "Test case is Failed is"+result.getName());
    		test.log(Status.FAIL, "Test case is Failed is"+result.getThrowable());
    		
    		String screenshotpath=ScreenshotMethod(driver,result.getName());
    		test.addScreenCaptureFromPath(screenshotpath);
    		
    	}
    	else if(result.getStatus()==ITestResult.SKIP)
    	{
    		test.log(Status.SKIP, "Test case is Skipped is"+result.getName());
    	}
    	else if(result.getStatus()==ITestResult.SUCCESS)
    	{
    		test.log(Status.PASS, "Test case is passed is"+result.getName());
    	}
    }
      
       public static String ScreenshotMethod(WebDriver driver,String screenshotname) throws IOException
       {
    	   File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
    	   String destination="./Screenshot/"+screenshotname+"jpeg";
    	   org.openqa.selenium.io.FileHandler.copy(src, new File(destination));
		   return destination;
    	   
       }
    
}


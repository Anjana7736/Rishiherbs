package testpkg;

import org.testng.annotations.Test;

import basepkg.RH_BaeClass;

public class RH_LoginTest extends RH_BaeClass {
	@Test(priority=1)
	public void MyAccountTest()
	{
    	test=extent.createTest("MyAccount Test");

		login.MyAccount();         
	}
	
	@Test(priority=2)
	public void LoginClickTest()
	{
    	test=extent.createTest("LoginClick Test");
    	login.LoginClick();

	}
	
            @Test(priority=3)
	public void LogindetailsTest() throws Exception 
	{
      test=extent.createTest("Logindetails Test");
           
		login.SetvalueLogin("anjanapariyapurath.25@gmail.com","Ammmu@1234");
		login.LoginSubmitClick();
		Thread.sleep(3000);
	}

}


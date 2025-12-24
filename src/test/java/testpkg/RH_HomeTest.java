package testpkg;

import org.testng.annotations.Test;

import basepkg.RH_BaeClass;

public class RH_HomeTest extends RH_BaeClass {
	@Test(priority=1)
	public void HealthclickTest() throws Exception
	{
		test=extent.createTest("Healthclick Test");
		home.Healthclick();
	}
	
	@Test(priority=2)
	public void SortTest()
	{
		test=extent.createTest("Sort Test");
		home.SortProduct("Price (Low > High)");
	}
	
	@Test(priority=3)
	public void AddToCartTest()
	{
		test=extent.createTest("AddToCartTest");
		home.AddToCart();
	}

}


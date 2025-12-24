package testpkg;

import org.testng.annotations.Test;

import basepkg.RH_BaeClass;

public class RH_CartTest extends RH_BaeClass {
	@Test(priority=1)
	public void CartIconTest() throws Exception
	{
    	test=extent.createTest("CartIcon Test");

		cart.CartIconClick();
	}
           @Test(priority=2)
	public void CheckoutTest()
	{
    	test=extent.createTest("Checkout Test");

		cart.CheckoutClick();
	}
	@Test(priority=3)
	public void ProceedToCart()
	{
    	test=extent.createTest("ProceedToCart Test");
               cart.ProceedToCheckoutClick();
	}
}


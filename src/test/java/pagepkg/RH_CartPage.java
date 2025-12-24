package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RH_CartPage {

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"cart-btn-toggle\"]/i")
	WebElement Cartclick;

	@FindBy(xpath="//*[@id=\"cart-dropdown\"]/div/div/div[2]/a")
	WebElement Checkoutclick ;
	
	@FindBy(xpath="/html/body/div[1]/div[2]/div/div[2]/div[3]/div/a[1]")
	WebElement ProceedTocheckout;
	
   public RH_CartPage(WebDriver driver) {
    this.driver=driver;
    PageFactory.initElements(driver, this);}

	public void CartIconClick() throws Exception
	{
		Cartclick.click();
		Thread.sleep(3000);
	}
	public void CheckoutClick()
	{
		Checkoutclick.click();
	}
	
	public void ProceedToCheckoutClick()
	{
		ProceedTocheckout.click();
	}
}



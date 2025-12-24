package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RH_LoginPage {
WebDriver driver;
	
	@FindBy(xpath="//a[@title=\"My Account\"]")
	WebElement MyAccountClick;
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[1]/ul/li[5]/a")
	WebElement LoginClick;

	@FindBy(xpath="//*[@id=\"cont-login-with-email\"]/form/div[1]/input")
	WebElement Emailid;
	
	@FindBy(xpath="//*[@id=\"cont-login-with-email\"]/form/div[2]/input")
	WebElement Password;
	
	@FindBy(xpath="//*[@id=\"cont-login-with-email\"]/form/button[1]")
	WebElement LoginButtonClick;

	public RH_LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
	
	public void MyAccount()
	{
		MyAccountClick.click();	
	}
	public void LoginClick()
	{
		WebDriverWait wait = new WebDriverWait(driver,  Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(LoginClick));
		LoginClick.click();	
     }
	public void SetvalueLogin(String email,String pass)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(Emailid));
		Emailid.sendKeys(email);
		Password.sendKeys(pass);	
	}
	public void LoginSubmitClick()
	{
                           LoginButtonClick.click();
	}
}



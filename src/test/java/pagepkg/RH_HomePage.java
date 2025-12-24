package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RH_HomePage {
WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"menu\"]/ul/li[2]/a")
	WebElement HealthClick;
	
	@FindBy(id="input-sort")
	WebElement SortProduckClick;
	
            @FindBy(xpath="//*[@id=\"content\"]/div[3]/div[1]/div/div/div[2]/div/button/span")
	WebElement ProductToCart;
	
            public RH_HomePage(WebDriver driver) {
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    	}
     public void Healthclick() throws Exception
     {
    	HealthClick.click(); 
    	Thread.sleep(3000);
     }
    
    public void SortProduct(String LowToHigh)
     {
    	 Select Sort=new Select(SortProduckClick);
    	 Sort.selectByVisibleText(LowToHigh);
    	 
     }
     
     public void AddToCart()
     {
    	 ProductToCart.click();
     }
}




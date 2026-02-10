package packagename.AmazonProject;



import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginpage_Amazon 
{
	WebDriver driver;
	@FindBy(xpath="//span[@class='nav-line-2 ']")
	WebElement hover;
	
	@FindBy(xpath="(//span[text()='Sign in'])[1]")
	WebElement SIGNIN;
	
	@FindBy(id="ap_email_login")
	WebElement email;
	
	@FindBy(name="password")
	WebElement pass;
	
	public void hoverover(WebDriver driver)
	{
		Actions a1=new Actions(driver);
		a1.moveToElement(hover).perform();
	}
	public void signin()
	{
		SIGNIN.click();
	}
	
	public void EMAIL()
	{
		email.sendKeys("7827696528"+Keys.ENTER);
	}
	public void PASS()
	{
		pass.sendKeys("9234750047"+Keys.ENTER);
	}
	
	loginpage_Amazon (WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="twotabsearchtextbox")
	WebElement search;
	public void SEARCH()
	{
		search.sendKeys("shoe"+Keys.ENTER);
	}
	@FindBy(xpath="//div[@class='a-section aok-relative s-image-tall-aspect']")
	List<WebElement> product;
	
	/*public void clickonProduct() throws InterruptedException
	{
		 

        product.get(0).click();
        Thread.sleep(3000);
	
	}*/
	
	   public void clickonProduct() throws InterruptedException
	    {
	        String parent = driver.getWindowHandle();   // save parent

	        product.get(0).click();
	        
	        Thread.sleep(3000);
	       // Set<String> windows = driver.getWindowHandles();

	        for (String w : driver.getWindowHandles())
	        {
	            if (!w.equals(parent))
	            {
	                driver.switchTo().window(w);        // switch to child
	                break;
	            }
	        }
	    }
	
	
	


	
	
	@FindBy(id="add-to-cart-button")
	WebElement cart;
	public void CART() throws InterruptedException
	{
		cart.click();
		Thread.sleep(5000);
		
	
	}
	
	////input[@id='add-to-cart-button']
	
	//a-section aok-relative s-image-tall-aspect
	

}

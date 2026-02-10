package packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage_Amazon 
{
	WebDriver driver;
	@FindBy(xpath="//span[@id='nav-link-accountList-nav-line-1']")
	WebElement Hoverover;
	
	@FindBy(xpath="(//span[text()='Sign in'])[1]")
	WebElement SIGNIN;
	
	public void moveCursor(WebDriver driver)
	{
		Actions a1=new Actions(driver);
		a1.moveToElement(Hoverover).perform();
	}
	public void signin()
	{
		SIGNIN.click();
	}
	public HomePage_Amazon(WebDriver driver)
	{
		PageFactory.initElements( driver,this);
	}
	
	
	
	

}

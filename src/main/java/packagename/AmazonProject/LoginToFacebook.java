package packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginToFacebook 
{
	WebDriver driver;
	@FindBy(id="email")
	WebElement un;
	
	@FindBy(id="pass")
	WebElement pwd;
	
	@FindBy(name="login")
	WebElement login;
	
	public void username()
	{
		un.sendKeys("rvpra05@gmail.com");
	}
	public void password()
	{
		pwd.sendKeys("9234750047");
	}
	public void login()
	{
		login.click();;
	}
	public LoginToFacebook(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
		
	}
	
	


}

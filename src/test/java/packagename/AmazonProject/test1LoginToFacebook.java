package packagename.AmazonProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class test1LoginToFacebook
{
	@Test
	public void testlogin()
	{
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		LoginToFacebook loginfb=new LoginToFacebook (driver);
		loginfb.username();
		loginfb.password(); 
		loginfb.login();
		
	}

}

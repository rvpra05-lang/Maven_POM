package packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Testcase1_Amazonlogin extends AmazonBaseClass 
{
	//WebDriver driver;
	@Test
	public void homepage() throws InterruptedException
	{
		driver.navigate().refresh();
		/*HomePage_Amazon home=new HomePage_Amazon (driver);
		home.moveCursor(driver);
		home.signin();*/
		loginpage_Amazon in=new loginpage_Amazon (driver);
		in.hoverover(driver);
		in.signin();
		in.EMAIL();
		in.PASS();
		in.SEARCH();
		in.clickonProduct();
		in.CART();
	}
	

}

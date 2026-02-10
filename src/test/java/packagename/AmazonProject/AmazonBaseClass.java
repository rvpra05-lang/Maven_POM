package packagename.AmazonProject;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class AmazonBaseClass 
{
	WebDriver driver;
	@BeforeMethod
	public void launchbrowser()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.navigate().refresh();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS))//old syntax present in old version .depreceated now.
	}
	/*@AfterMethod
	public void quitbrowser()
	{
		driver.quit();
	}*/
	

}

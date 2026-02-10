package packagename.AmazonProject;

import org.testng.annotations.Test;

public class Testcase1_AmazonHome extends  AmazonBaseClass 
{
	
	@Test
	public void home()
	{
		driver.navigate().refresh();
		HomePage_Amazon home=new HomePage_Amazon (driver);
		home.moveCursor(driver);
		home.signin();
	}

}

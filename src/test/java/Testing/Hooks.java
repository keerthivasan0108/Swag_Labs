package Testing;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

import Utility.util;

public class Hooks {
	WebDriver dr;
	@BeforeClass
	public void Before_class() {
		util u = new util();
		dr = u.chrome_launch("https://www.saucedemo.com");
				
	}
	
//	@AfterClass
//	public void After_class() {
//		dr.close();
//	}
}

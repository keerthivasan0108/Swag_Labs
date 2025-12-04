package POM_Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Checkout {
	WebDriver dr;

	public Checkout(WebDriver dr) {
		super();
		this.dr = dr;
	}
	
	public void checkout() {
		dr.findElement(By.id("checkout")).click();
	}
	
	public String form() {
		dr.findElement(By.id("first-name")).sendKeys("name");
		dr.findElement(By.id("last-name")).sendKeys("last");
		dr.findElement(By.id("postal-code")).sendKeys("123");
		
		dr.findElement(By.id("continue")).click();
		dr.findElement(By.id("finish")).click();
		String msg = dr.findElement(By.className("complete-header")).getText();
		return msg;
		
	}
	
}

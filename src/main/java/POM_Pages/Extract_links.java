package POM_Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Extract_links {
	WebDriver dr;

	public Extract_links(WebDriver dr) {
		super();
		this.dr = dr;
	}
	
	public void print_links() {
		List<WebElement> list = dr.findElements(By.xpath("//a"));
		
		for(WebElement w:list) {
			if(!w.getText().isEmpty()) {
			System.out.println(w.getText());}
		}
		
	}
	
}

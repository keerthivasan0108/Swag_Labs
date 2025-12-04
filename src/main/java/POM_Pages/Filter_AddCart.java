package POM_Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Filter_AddCart {
	
	WebDriver dr;
	
	public Filter_AddCart(WebDriver dr) {
		super();
		this.dr = dr;
	}


	public void filter() {
		
		WebElement wb = dr.findElement(By.className("product_sort_container"));
		Select select = new Select(wb);
		select.selectByIndex(1);
		
	}
	
	public void add_product() {
		dr.findElement(By.xpath("//div[@class=\"inventory_list\"][1]/div[1]//div[@class=\"pricebar\"]/button")).click();
	}
	
	public String validate_product() {
		dr.findElement(By.className("shopping_cart_link")).click();
		String s = dr.findElement(By.className("inventory_item_name")).getText();
		return s;
	}
	
	
	
}

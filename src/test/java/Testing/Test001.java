package Testing;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.xml.crypto.dsig.spec.ExcC14NParameterSpec;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import Excel.Excel_functions;
import POM_Pages.Checkout;
import POM_Pages.Filter_AddCart;
import POM_Pages.TitleUrl;
import POM_Pages.User;
import Utility.util;

public class Test001 extends Hooks{
	
	
	
	static TitleUrl page;
	
	@Test
	public void test1() throws IOException {
		page = new TitleUrl(dr);
		
		assertEquals(page.getTitle(),"Swag Labs");
		assertEquals(page.getUrl(),"https://www.saucedemo.com/");
			
		
	}
	
	@Test
	public void test2() throws IOException {
		page = new TitleUrl(dr);
		Excel_functions excel = new Excel_functions();
		HashMap<Integer,User>map =  excel.Excel_read();
		String ur ="";
		String pass = "";
		for(Map.Entry<Integer, User>ma :map.entrySet()) {
			User obj = ma.getValue();
			ur = obj.username;
			pass = obj.password;
		}
		
		page.userName(ur);
		page.PassWord(pass);
		page.Login();
		Filter_AddCart add_cart = new Filter_AddCart(dr);
		add_cart.filter();
		add_cart.add_product();
		assertEquals(add_cart.validate_product(),"Test.allTheThings() T-Shirt (Red)");

	}
	
	@Test
	public void test3() {
		Checkout check = new Checkout(dr);
		check.checkout();
		assertEquals( check.form(),"Thank you for your order!");
	}
	
	

	
}

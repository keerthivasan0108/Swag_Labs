package Testing;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Excel.Excel_functions;
import POM_Pages.Extract_links;
import POM_Pages.TitleUrl;
import POM_Pages.User;

public class Test002 extends Hooks{
	
	static TitleUrl page;
	
	@Test
	public void test() throws IOException {
		page = new TitleUrl(dr);
		Excel_functions excel = new Excel_functions();
		excel.Excel_read();
		HashMap<Integer,User>map =  excel.Excel_read();
		for(Map.Entry<Integer, User>ma :map.entrySet()) {
			User obj = ma.getValue();
			page.userName(obj.username);
			page.PassWord(obj.password);
		}
		page.Login();
		Extract_links link = new Extract_links(dr);
		link.print_links();
		
	}
	
}

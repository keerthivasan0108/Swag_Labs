package Excel;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import POM_Pages.User;

public class Excel_functions {
	HashMap<Integer,User> hs = new HashMap<>();
	public HashMap<Integer,User> Excel_read() throws IOException {
		String filename = "Data.xlsx";
    	String sheetname1 = "Sheet1";
    	
    	FileInputStream fis = new FileInputStream(filename);
    	@SuppressWarnings("resource")
		XSSFWorkbook wb = new XSSFWorkbook(fis);
    	XSSFSheet sh1 = wb.getSheet(sheetname1);
    	
    	
    	XSSFRow r = sh1.getRow(0);
    	XSSFCell cell1 = r.getCell(0);
    	XSSFCell cell2 = r.getCell(1);
    	String ur = cell1.toString();
    	String pass = cell2.toString();
    	hs.put(1, new User(ur,pass));
    	return hs;
    	
	}
	
	public void show() {
		for(Map.Entry<Integer, User>map :hs.entrySet()) {
			User obj = map.getValue();
			obj.printt();
		}
		
		
	}
	
}

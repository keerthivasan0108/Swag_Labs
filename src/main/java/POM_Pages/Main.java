package POM_Pages;

import java.io.IOException;

import Excel.Excel_functions;

public class Main {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		Excel_functions obj = new Excel_functions();
		obj.Excel_read();
		obj.show();
	}

}

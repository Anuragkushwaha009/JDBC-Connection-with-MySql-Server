package com.JDBCcurdOperations;

import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import au.com.bytecode.opencsv.CSVReader;


public class DMLusingCSVFile {
	public static String csvfilePath= "./CSV Test Data/Test_Data.csv";
	public static void main(String[] args) throws Exception {
		CSVReader reader =new CSVReader (new FileReader(csvfilePath));
		String[] csvCell;
		reader.readNext();
		while((csvCell =reader.readNext())!=null){
			String book_no =csvCell[0];
			String title =csvCell[1];
			String sub_code =csvCell[2];
			String author =csvCell[3];
			String publisher =csvCell[4];
			String status =csvCell[5];
			String yop =csvCell[6];
			int price =Integer.parseInt(csvCell[7]);

			Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/seleniumtestdb","root","Coforge@123456") ;

			Statement stmt =conn.createStatement();
			String s = String.format("insert into book_detl values('%s','%s','%s','%s','%s','%s','%s',%d)",book_no,title,sub_code,author,publisher,status,yop,price);
			stmt.execute(s);
			conn.close();
			System.out.println("Statement Executed : Inserted Value Successfully");
		}
		reader.close();

	}
	

}

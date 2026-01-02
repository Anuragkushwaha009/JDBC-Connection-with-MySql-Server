package com.JDBCcurdOperations;

import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.Statement;

public class DMLManipulation {
	
	public static void main(String[] args) throws Exception {
		//1. Create Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/seleniumtestdb","root","Coforge@123456") ;
		//2. Create and execute statement	
		Statement stmt =conn.createStatement();
//		String s = "insert into book_detl values('BI003','Clones','Bio','Ian','XYZ','S','2002',1700.0000)";
		String s1="Insert into book_detl (book_no,title,sub_code,author,publisher,status,yop,price) Values('BI005','Clones','Bio','Ava','XYZ','S','2003',700.0000),('BI004','Humonoid','Bio','Raj','XYZ','S','2007',900.0000)";
//		stmt.execute(s);
		stmt.execute(s1);
		//3. Close connection
		
		
		conn.close();
		System.out.println("Statement Executed : Inserted Value Successfully");
		
		

		
	}

}

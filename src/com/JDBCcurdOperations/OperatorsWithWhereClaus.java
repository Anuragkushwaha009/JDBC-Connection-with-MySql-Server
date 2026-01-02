package com.JDBCcurdOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

import java.sql.Statement;

public class OperatorsWithWhereClaus {

	public static void main(String[] args) throws Exception {
		//1. Create Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/seleniumtestdb","root","Coforge@123456") ;
		//2. Create and execute statement	
		Statement stmt =conn.createStatement();
		 String query= "select * from book_detl where price>300";
//			stmt.execute(s);
			ResultSet rs = stmt.executeQuery(query);
			while(rs.next()) {
				System.out.println("Bno: "+rs.getString("book_no"));
				System.out.println("tit: "+rs.getString("title"));
				System.out.println("scode: "+rs.getString("sub_code"));
				System.out.println("aut: "+rs.getString("author"));
				System.out.println("pub: "+rs.getString("publisher"));
				System.out.println("stats: "+rs.getString("status"));
				System.out.println("yop: "+rs.getString("yop"));
				System.out.println("price: "+rs.getString("price"));


			}
	}

}

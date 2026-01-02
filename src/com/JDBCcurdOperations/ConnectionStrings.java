package com.JDBCcurdOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConnectionStrings {
	static final String DB_URL= "jdbc:mysql://127.0.0.1:3306/seleniumtestdb";
	static final String USER = "root";
	static final String PASS = "Coforge@123456";
	static final String QUERY = "select * from seleniumtestdb.book_detl";

	public static void main(String[] args) {
		try(Connection conn = DriverManager.getConnection(DB_URL,USER,PASS)) {
			Statement stmt =conn.createStatement();
			ResultSet rs =stmt.executeQuery(QUERY);
			while(rs.next()) {
				System.out.println("Bno: "+rs.getString("book_no"));
				System.out.println("tit: "+rs.getString("title"));
				System.out.println("scode: "+rs.getString("sub_code"));
				System.out.println("aut: "+rs.getString("author"));
			}
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
	}

}

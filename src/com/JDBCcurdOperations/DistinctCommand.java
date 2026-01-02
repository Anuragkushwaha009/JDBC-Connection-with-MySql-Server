package com.JDBCcurdOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DistinctCommand {

	public static void main(String[] args) throws Exception {
		//1. Create Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/seleniumtestdb","root","Coforge@123456") ;
		//2. Create and execute statement	
		Statement stmt =conn.createStatement();

		String query="select distinct job from emp";
//		stmt.execute(s);
		ResultSet rs = stmt.executeQuery(query);
		while(rs.next()) {
			System.out.println("Job : "+rs.getString("job"));
		
		
		}
	}

}

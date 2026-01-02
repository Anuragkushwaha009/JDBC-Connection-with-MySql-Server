package com.JDBCcurdOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

import java.sql.Statement;

public class DateFunction {

	public static void main(String[] args) throws Exception {
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/seleniumtestdb","root","Coforge@123456") ;
		Statement stmt =conn.createStatement();

		ResultSet r1 = stmt.executeQuery("SELECT CURRENT_DATE(), CURDATE(), NOW(), SYSDATE()");
        while(r1.next()) System.out.println(r1.getDate(1)+" | "+r1.getDate(2)+" | "+r1.getTimestamp(3)+" | "+r1.getTimestamp(4));

        // Difference between two dates (days, months, years)
        ResultSet r2 = stmt.executeQuery("SELECT DATEDIFF('2025-03-02','2024-01-15') AS days, TIMESTAMPDIFF(MONTH,'2024-01-15','2025-03-02') AS months, TIMESTAMPDIFF(YEAR,'2024-01-15','2025-03-02') AS years");
        while(r2.next()) System.out.println("Days:"+r2.getInt("days")+" Months:"+r2.getInt("months")+" Years:"+r2.getInt("years"));

	}

}

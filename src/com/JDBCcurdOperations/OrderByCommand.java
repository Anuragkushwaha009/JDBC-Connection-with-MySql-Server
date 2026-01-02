package com.JDBCcurdOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class OrderByCommand {
	public static void main(String[] args) throws Exception {

		Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/seleniumtestdb","root","Coforge@123456") ;
		Statement stmt =conn.createStatement();
		 String query= "select * from emp order by ename;";

			ResultSet rs = stmt.executeQuery(query);
			while(rs.next()) {
				System.out.println("Empno: "+rs.getString("EMPNO"));
				System.out.println("Ename: "+rs.getString("ENAME"));
				System.out.println("Job: "+rs.getString("JOB"));
				System.out.println("MGR: "+rs.getString("MGR"));
				System.out.println("HIREDATE: "+rs.getString("HIREDATE"));
				System.out.println("SAL: "+rs.getString("SAL"));
				System.out.println("COMM: "+rs.getString("COMM"));
				System.out.println("DEPTNO: "+rs.getString("DEPTNO"));


			}
	}
}

package com.exception;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ExceptionDemo5 {


	public static void main(String[] args) throws ClassNotFoundException, SQLException {
			System.out.println("hello");
		
		//1.Loading the driver
		//While loading the driver: Unhandled exception type ClassNotFoundException
			Class.forName("com.mysql.cj.jdbc.Driver");
	        System.out.println("Driver Class loaded successfully");
		
		//2.Establishing the connection object info
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch79","root","2004");
		
		//3. Creating the statement object info
		Statement st =con.createStatement();
		
		//4.create resultset to display the info
//		String sql="select * from emp";
//		ResultSet sr= st.executeQuery(sql);
//		while(sr.next()) {
//			System.out.print(sr.getInt(1) + " ");
//			System.out.print(sr.getString(2) + " ");
//			System.out.print(sr.getString(3) + " ");
//			System.out.print(sr.getInt(4) + " ");
//			System.out.print(sr.getDate(5) + " ");
//			System.out.print(sr.getInt(6) + " ");
//			System.out.print(sr.getInt(7) + " ");
//			System.out.print(sr.getInt(8) + " ");
//			System.out.print("=====================");
//		}
		///Inserting
//		String sql = "insert into emp values(8001,'CHANDU','DEVELOPER',7369,"
//		           + "'2024-01-15',2500,500,10)";
//
//		int sr = st.executeUpdate(sql);
//
//		System.out.println(sr + " record inserted successfully");
		
		///Updating
//		String sql = "update emp set sal=3500 where empno=8001";
//
//		int rows = st.executeUpdate(sql);
//
//		System.out.println(rows + " record updated successfully");

		///deleting
		String sql = "delete from emp where empno=8001";

		int rows = st.executeUpdate(sql);

		System.out.println(rows + " record deleted successfully");
		//5.close the statement,result,connection
		st.close();
		con.close();
	}

}

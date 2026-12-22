package com.jdbc.da.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JBDCDemo1 {

	public static void main(String[] args) {
		try {
			// Loading the driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Establishing the connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "2004");

			// Create the statement
			Statement s = con.createStatement();

			
			int n = s.executeUpdate("insert into student values(2,'Chandu',900)");

			if (n > 0) {
				System.out.println("Values inserted");
			} else {
				System.out.println("Values not inserted");
			}
		} catch (Exception e) {
		}

	}
}

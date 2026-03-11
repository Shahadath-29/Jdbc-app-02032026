package com.codegnan.javaapp02032026.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MainProgram4 {
	public static void main(String[] args) {
		Connection dbConn = null;
		Statement dbStmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050", "root" ,"Dad143@sis");
			dbStmt = dbConn.createStatement();
			
			String sql1 = "INSERT INTO employee_information ";
			sql1 += "VALUES(";
			sql1 += "108, 'sai', 'Kumar', '2020-12-31', 'kumar@gmail.com', '1122334455'";
			sql1 += ")";			
			int noOfRowsAffected = dbStmt.executeUpdate(sql1);
			if (noOfRowsAffected != 0) {
				System.out.println("Record saved successfully...");
			}
			
			String sql2 = "UPDATE employee_information ";
			sql2 += "SET mobile_number=9988776655 ";
			sql2 += "WHERE employee_id=102";			
			noOfRowsAffected = dbStmt.executeUpdate(sql2);
			if (noOfRowsAffected != 0) {
				System.out.println("Record updated successfully...");
			} else {
				System.out.println("Record not updated...");
			}
			
			String sql3 = "DELETE FROM employee_information WHERE employee_id=108";
			noOfRowsAffected = dbStmt.executeUpdate(sql3);
			if (noOfRowsAffected != 0) {
				System.out.println("Record deleted successfully...");
			} else {
				System.out.println("Record not deleted...");
			}
		} catch(ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			try {
				if (dbStmt != null) {
					dbStmt.close();					
				}
				
				if (dbConn != null) {
					dbConn.close();
				}
			} catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
	}
}
package com.codegnan.javaapp02032026.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MainProgram3 {
	public static void main(String[] args) {
		Connection dbConn = null;
		Statement dbStmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050", "root" ,"Dad143@sis");
			dbStmt = dbConn.createStatement();
			
			/*String sql = "UPDATE employee_information ";
			sql += "SET mobile_number=9988776655 ";
			sql += "WHERE employee_id=111";*/
			
			/*String sql = "UPDATE employee_information ";
			sql += "SET mobile_number=9988776655 ";
			sql += "WHERE employee_id=107";
			
			int noOfRowsAffected = dbStmt.executeUpdate(sql);
			if (noOfRowsAffected != 0) {
				System.out.println("Record updated successfully...");
			} else {
				System.out.println("Record not updated...");
			}*/
			
			//String sql = "DELETE FROM employee_information WHERE employee_id=111";
			String sql = "DELETE FROM employee_information WHERE employee_id=107";
			
			int noOfRowsAffected = dbStmt.executeUpdate(sql);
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
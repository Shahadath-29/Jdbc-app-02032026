package com.codegnan.javaapp02032026.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MainProgram2 {
	public static void main(String[] args) {
		Connection dbConn = null;
		Statement dbStmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050","root","Dad143@sis");
			
			dbStmt = dbConn.createStatement();
			
			String sql = "INSERT INTO employee_information ";
			sql += "VALUES(";
			sql += "106,'Bharat','Sharma','2020-12-31','bharat@gmail.com','12345'";
       		sql +=")";
       		
       		int noOfRowsAffected = dbStmt.executeUpdate(sql);
			if(noOfRowsAffected != 0) {
				System.out.println("Record 1 Saved Successfully");
			}
       		
		    sql = "INSERT INTO employee_information ";
			sql += "VALUES(";
			sql += "107, 'Akash', 'Sharma', '2020-12-31', 'akash@gmail.com', '1234512'";
			sql += ")";
			
			noOfRowsAffected = dbStmt.executeUpdate(sql);
			if(noOfRowsAffected != 0) {
				System.out.println("Record 2 Saved Successfully");
			}
			
		}catch(ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		}catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}finally {
			try {
				if(dbStmt != null) {
					dbStmt.close();
					
				}
				if(dbConn !=  null) {
					dbConn.close();
					
				}
			}catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
	}

}

package hello; 

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class Practice {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		Connection conn=null;
		PreparedStatement pstmt=null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Connecting to MySQL Database...");
			conn=DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/",
					"root",
					"Rakshana01!**!"
					);
			Statement stmt=conn.createStatement();
			stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS practice_db");
			stmt.executeUpdate("USE practice_db");
			
			String createTableSql=
					"CREATE TABLE IF NOT EXISTS practice_tb("
					+"id INT AUTO_INCREMENT PRIMARY KEY,"
					+"num1 INT,"
					+"num2 INT,"
					+"result INT"
					+")";
			stmt.executeUpdate(createTableSql);
			stmt.close();
			System.out.println("Database and Table ready!/n");
			
			System.out.println("enter 1st no:");
			int num1=scanner.nextInt();
			int num2=scanner.nextInt();
			int sum= num1+num2;
			
			String insertSql="INSERT INTO practice_tb(num1,num2,result)VALUES(?,?,?) ";
			
			pstmt=conn.prepareStatement(insertSql);
			pstmt.setInt(1, num1);
			pstmt.setInt(2, num2);
			pstmt.setInt(3, sum);
			
			int rowsAffected=pstmt.executeUpdate();
			
			if(rowsAffected>0) {
				System.out.println("Success the calculation was stored in the ddatabase");
				System.out.println("Saved Record->"+num1+"+"+num2+"="+sum);
				
			}
			else {
				System.out.println("Failed to store the result");
			}
			
					
					
		}
		catch(Exception e) {
			System.out.println("Error occured:"+e.getMessage());
			e.printStackTrace();
		}
		finally {
			try {
				if(pstmt!=null)pstmt.close();
				if(conn!=null)conn.close();
				scanner.close();
			}
			catch(Exception ex) {
				ex.printStackTrace();
			}
		}
	}

}

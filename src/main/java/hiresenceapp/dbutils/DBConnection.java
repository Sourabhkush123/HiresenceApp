package hiresenceapp.dbutils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
   private static Connection conn;
   public static void openConnection(String dburl,String username,String password) {
	   try {
		   conn=DriverManager.getConnection(dburl,username,password);
		   System.out.println("Connected successfully to the database");
		   
	   }catch(SQLException ex) {
		   System.out.println("Cannot open the connection in DBConnection");
		   ex.printStackTrace();
	   }
   }
   public static Connection getConnection()throws SQLException{
	   if(conn==null) {
		   throw new SQLException("Connection not opened!");
		   
	   }
	   return conn;
	   
   }
   public static void closeConnection() {
	   if(conn!=null) {
		   try {
			   conn.close();
			   System.out.println("Connection cloes sucessfully!");
			   
		   }catch(SQLException ex) {
			   System.out.println("cannot close the connection in DBConnection");
			   ex.printStackTrace();
		   }
	   }
   }
}

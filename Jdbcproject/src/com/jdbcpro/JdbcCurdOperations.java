package com.jdbcpro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class JdbcCurdOperations {

	public static void main(String[] args) {
		 Connection con = null;                                // connection is the datatype  Used to connect Java with MySQL
		 ResultSet rs = null;                                  // Used to store data that we get from databas
		
		 try {
			 
         Class.forName("com.mysql.cj.jdbc.Driver");           //loading the driver  //This tells Java to load the MySQL driver so it can communicate with the database.
         System.out.println("Driver loaded");   
	
	
		String url =  "jdbc:mysql://localhost:3306/studentdetails";                    //establishing the connection with database
		String username = "root";
		String password = "root";
		
		con = DriverManager.getConnection(url, username, password);                    //This connects Java to the MySQL server (your database studentdetails).
		System.out.println("connectin established");
		
	
		//create (INSERT)
		
		String insertQuery = "INSERT INTO stddetails (std_id, std_name, std_age , std_gender) VALUES (?,?,?,?)";
	    PreparedStatement psInsert = con.prepareStatement(insertQuery);
	    psInsert.setInt(1, 101);
	    psInsert.setString(2 , "Ammu Keetha");
	    psInsert.setInt(3, 30);
	    psInsert.setString(4, "Female");
	    
	    int insertCount = psInsert.executeUpdate();       // Executes the query, returns how many rows were affected
		System.out.println(insertCount + "rows inserted");
		psInsert.close();
	
		//UPDATE
		 String UpdateQuery ="UPDATE stddetails SET std_age = ? WHERE std_id = ?";
		   PreparedStatement psUpdate = con. prepareStatement(UpdateQuery);                      //it is used to exexute the quuery 
		   psUpdate.setInt(1,  26);
		   psUpdate.setInt(2,  101);
		   
		   int updateCount = psUpdate.executeUpdate(); // Returns how many rows updated
		   System.out.println(updateCount);
		   psUpdate.close();
		   
		   //DELETE 
		   String deleteQuery = "DELETE FROM stddetails WHERE std_id = ?";
		   PreparedStatement psDelete = con. prepareStatement(deleteQuery); 
		   psDelete.setInt(1,100);
		   
		   
		   int deleteCount = psDelete.executeUpdate();
		   System.out.println(deleteCount);
		   psDelete.close();
		   
		//READ
	   
	    String  querry = "select * from stddetails";
	    PreparedStatement psSelect = con. prepareStatement(querry);                      //it is used to exexute the quuery 
	    rs = psSelect.executeQuery();
	    while(rs.next()) {                              //used while because we dont know how much data is presented
	    	System.out.println(rs.getInt("std_id")+"  "+ rs.getString("std_name")+"  "+rs.getString("std_age")+"  "+ rs.getString("std_gender"));
	    	
	    }
	   rs.close();
	   psSelect.close();
	   
	   
	  
		 }
		 
	   catch(Exception e){
			e.printStackTrace();	
	   }
	   
	   finally {
		   try {
		 if(con != null)  con.close();       //If your connection fails, con, st, or r may be null, causing a NullPointerException.
		 if(rs   != null)  rs.close();
		   }
		   catch(Exception e){
				e.printStackTrace();	
		   }
	   }
	}
}
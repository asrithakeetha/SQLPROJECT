package com.jdbcpro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;



/*1. load the driver
 *2. establisg connection to databade
   using driver manager, url, usernamp, poassword
   
*/
public class JdbsDemo {
	

	public static void main(String[] args) {
		 Connection con=null;                                // connection is the datatype 
		 Statement st = null;
		 ResultSet r=null;
		try {
          Class.forName("com.mysql.cj.jdbc.Driver");           //loading the driver
          System.out.println("Driver loaded");   
	
	}
	catch(Exception e){
		e.printStackTrace();
		
	}
		String url =  "jdbc:mysql://localhost:3306/studentdetails";                    //establishing the connection with database
		String username = "root";
		String password = "root";
		try {
		 con = DriverManager.getConnection(url, username, password);
		System.out.println("connectin established");
		}
		catch(Exception e){
		e.printStackTrace();	
		}
		
	   try{
		   st = con.createStatement();                   //statement is given to the database from jdbc means passing information that i want the data
		   System.out.println("statement created");      //create stamet is present in executequey metho 
	   }
		catch(Exception e){
		e.printStackTrace();	
	    }
	   try {
	   String  querry = "select*from stddetails";
	    r =st.executeQuery(querry);                     //it is used to exexute the quuery 
	    while(r.next()) {                              //used while because we dont know how much data is presented
	    	System.out.println(r.getInt("std_id")+"  "+ r.getString("std_name")+"  "+r.getString("std_age")+"  "+ r.getString("std_gender"));
	    	
	    }
	   
	   }
	   catch(Exception e){
			e.printStackTrace();	
   
	   }
	   finally {
		   try {
		  con.close();
		  st.close();
		  r.close();
		   }
		   catch(Exception e){
				e.printStackTrace();	
		   }
	   }
}
}
package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctors {

	
	private Connection con;
	 
	 public Doctors(Connection con) {
		 this. con =con;
		 
	 }
	 
	  
public void ViewDoctors() { 
		  
	 try {
		 
		 PreparedStatement ps=con.prepareStatement("select * from Doctors");
		 ResultSet rs = ps.executeQuery();
		 System.out.println("Doctors :");
		 System.out.println("+-----------------+---------------------+---------------------------+");
		 System.out.println("| Doctor ID       |  Name               | Specialization            |");
		 System.out.println("+-----------------+---------------------+---------------------------+");

		 while(rs.next()) {
		 int id = rs.getInt("id");
		 String name = rs.getString("name");
		String Specialization = rs.getString("Specialization");
		 System.out.printf("|%-18s|%-21s|%-28s|\n",id,name,Specialization);
		 System.out.println("+-----------------+---------------------+---------------------------+");

	  
	 }
}catch (SQLException e) {
	    e.printStackTrace();
		 
	 }
	  }
public boolean getDoctorById(int id) {
	 try {
		 PreparedStatement ps=con.prepareStatement("select * from Doctors where id = ?");
		 ps.setInt(1, id);
		 ResultSet rs = ps.executeQuery();
		 if(rs.next()) {
			 
			 return true;
		 }else {
			 return false; 
		 }
	 }catch (SQLException e) {
		    e.printStackTrace();
}
	 return false;

}
}


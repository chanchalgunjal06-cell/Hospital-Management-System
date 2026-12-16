package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class Patients {
	
	private Connection con;
	 private Scanner sc;
	 
	 public Patients(Connection con, Scanner sc) {
		 this. con =con;
		 this.sc =sc;
		 
	 }
	  public void AddPatient() {
		  System.out.println("Enter patient name :");
		  String name = sc.next();
		  
		  System.out.println("Enter Patient Age :");
		  int age=sc.nextInt(); 
		  
		  System.out.println("Enter patient Gender :");
		  String gender=sc.next();
		  
		  try {
    PreparedStatement ps=con.prepareStatement("insert into Patients (name,age ,gender)value(?,?,?)");
			  ps.setString(1, name);
			  ps.setInt(2, age);
			  ps.setString(3, gender);
			  
			  ps.executeUpdate();
			  System.out.println("Patient Added Successfully....");
		  }
			   catch (SQLException e) {
				    e.printStackTrace();	
		  }
	  }
	  
public void ViewPatients() {
		  
	 try {
		 
		 PreparedStatement ps=con.prepareStatement("select * from Patients");
		 ResultSet rs = ps.executeQuery();
		 System.out.println("Patients :");
		 System.out.println("+-----------------+---------------------+------------+-------------+");
		 System.out.println("| Patient ID      |  Name               | Age        | Gender      |");
		 System.out.println("+-----------------+---------------------+------------+-------------+");

		 while(rs.next()) {
		 int id = rs.getInt("id");
		 String name = rs.getString("name");
		 int age = rs.getInt("age");
		 String gender = rs.getString("gender");
		 System.out.printf("|%-16s|%-21s|%-12s|%-13s|/n", id,name,age,gender);
		 System.out.println("+-----------------+---------------------+------------+-------------+");

	  
	 }
 }catch (SQLException e) {
	    e.printStackTrace();
		 
	 }
	  }
 public boolean getPatientById(int id) {
	 try {
		 PreparedStatement ps=con.prepareStatement("select * from patients where id = ?");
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




 






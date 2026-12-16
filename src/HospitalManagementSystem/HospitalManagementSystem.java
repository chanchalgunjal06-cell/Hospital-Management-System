package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class HospitalManagementSystem {

	private static final String url = "jdbc:mysql://localhost:3307/Hospital";
	private static final String username = "root";
	private static final String password = "your_password";

	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");

		Scanner sc = new Scanner(System.in);

		Connection con = DriverManager.getConnection(url, username, password);

		Patients pat = new Patients(con, sc);
		Doctors Doct = new Doctors(con);

		while (true) {
			System.out.println("HOSPITAL MANAGEMENT SYSTEM");
			System.out.println("1.  Add Patient");
			System.out.println("2.  View Patient");
			System.out.println("3.  View Doctors");
			System.out.println("4.  Book Appointment");
			System.out.println("5.  Exit");
			System.out.println("Enter Your Choice :");

			int Choise = sc.nextInt();
			switch (Choise) {

			case 1:
				// Add Patient
				pat.AddPatient();
				break;

			case 2:
				// View Patient
				pat.ViewPatients();
				break;

			case 3:
				// View Doctors
				Doct.ViewDoctors();
				break;

			case 4:
				// Book Appointment
				bookAppointment(pat, Doct, con, sc);
				break;

			case 5:
				System.out.println("Thank you❤️");
				return;

			default:
				System.out.println("Enter Valid Choice :");
			}
		}
	}

	public static void bookAppointment(Patients pat, Doctors doct, Connection con, Scanner sc) {
		System.out.println("Enter patient Id :");
		int patientID = sc.nextInt();

		System.out.println("Enter Doctor Id :");
		int doctorID = sc.nextInt();

		System.out.println("Enter Appointment Date (YYYY-MM-DD) :");
		String appointmentDate = sc.next();

		if (pat.getPatientById(patientID) && doct.getDoctorById(doctorID)) {

			if (checkDoctorAvailability(con, doctorID, appointmentDate)) {
				try {
					PreparedStatement ps = con.prepareStatement(
							"insert into Appointments(patient_id,Doctor_id,appointment_date) values(?,?,?)");
					ps.setInt(1, patientID);
					ps.setInt(2, doctorID);
					ps.setString(3, appointmentDate);

					int rows = ps.executeUpdate();

					if (rows > 0) {
						System.out.println("Appointment Booked!");
					} else {
						System.out.println("Failed to book appointment!!");
					}

				} catch (SQLException e) {
					e.printStackTrace();
				}
			} else {
				System.out.println("Doctor Not Available on This date!!!!");
			}

		} else {
			System.out.println("Either Patient or Doctor Doesn't Exist!!!!!!!!");
		}
	}

	public static boolean checkDoctorAvailability(Connection con, int doctorID, String appointmentDate) {
		try {
			PreparedStatement ps = con.prepareStatement(
					"select count(*) from Appointments where Doctor_id = ? and appointment_date = ?");
			ps.setInt(1, doctorID);
			ps.setString(2, appointmentDate);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				return rs.getInt(1) == 0;   // 0 mhanje doctor free ahe
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}
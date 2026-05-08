package Lifelinehospital;

import java.time.LocalDateTime;

import java.util.*;

public class Appointmentbookings {

	ArrayList<String> appointments = new ArrayList<>();
	Scanner scanner = new Scanner(System.in);

	public void appointmentmenu() {

		while (true) {
			System.out.println("***appointmentmenu****");
			System.out.println("\n1. Book Appointment");
			System.out.println("2. View Appointments");
			System.out.println("3. Exit");

			System.out.print("Enter choice: ");
			int choice = scanner.nextInt();
			scanner.nextLine();

			switch (choice) {
			case 1:
				bookAppointment();
				break;
			case 2:
				viewAppointments();
				break;
			case 3:
				System.out.println("Thank you!");
				return;
			default:
				System.out.println("Invalid choice");
			}
		}
	}

	void bookAppointment() {

		System.out.println("******************");
		System.out.println("Patient Details");

		System.out.print("Enter patient ID: ");
		int patientID = scanner.nextInt();
		scanner.nextLine();

		System.out.print("Enter disease: ");
		String disease = scanner.nextLine();

		System.out.print("Enter doctor ID: ");
		int doctorID = scanner.nextInt();
		scanner.nextLine();

		LocalDateTime current = LocalDateTime.now();

		String date = current.getDayOfMonth() + "/" + current.getMonth() + "/" + current.getYear();
		String time = current.getHour() + ":" + current.getMinute() + ":" + current.getSecond();

		System.out.println("Booking date and time: " + date + " " + time);

		String record = "ID:" + patientID +  ", Disease:"+ disease +", DoctorId:" + doctorID
				+", Date:" + date + ", Time:" + time;
				
		appointments.add(record);

		System.out.println("Appointment booked successfully!");
	}

	void viewAppointments() {
		if (appointments.isEmpty()) {
			System.out.println("No appointments booked yet.");
		} else {
			System.out.println("\n--- Appointment List ---");
			for (String a : appointments) {
				System.out.println(a);
				System.out.println("------------------------");
			}
		}
	}

}
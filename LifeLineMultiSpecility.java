package Lifelinehospital;

import java.util.*;

public class LifeLineMultiSpecility {
	String AdminId = "Life";
	String AdminPass = "llh@2026";

	void adminlogin() {

		System.out.println("🏥 -------------------------------------");

		System.out.println("🙏 Welcome to Life Line Hospital");

		System.out.println("🏥 -------------------------------------");

		System.out.println("💻 Life Line Hospital Management System");

		System.out.println("🏥 -------------------------------------");

		System.out.println("======🔐 Admin Login======");

		Scanner sc = new Scanner(System.in);

		System.out.println("***************");

		System.out.print("🔑 Enter Admin Id: ");
		String adminId = sc.nextLine();

		System.out.print("👤 Enter Password: ");
		String password = sc.nextLine();

		if (adminId.equals(AdminId) && password.equals(AdminPass)) {
			System.out.println("------------------");

			System.out.println("✅ Login Successfully 🎉");

			System.out.println("------------------");
			while (true) {

				System.out.println("\n📋 Choose your option");

				System.out.println("-------------------");

				System.out.println("1️⃣ Patient Menu 👨‍⚕️");

				System.out.println("2️⃣ Appointment Bookings 📅");

				System.out.println("3️⃣ Doctor Menu 🩺");

				System.out.println("4️⃣ Bill 💳");

				System.out.println("5️⃣ Exit 🚪");

				System.out.println("-------------------");

				int i = sc.nextInt();

				switch (i) {
				case 1: {
					PatientOperations po = new PatientOperations();
					po.patientmenu();
					break;
				}
				case 2: {
					Appointmentbookings ab = new Appointmentbookings();
					ab.appointmentmenu();
					break;
				}
				case 3: {
					DoctorOperation dp = new DoctorOperation();
					dp.doctormenu();
					break;
				}
				case 4: {
					BillOperation bo = new BillOperation();
					bo.generateBill(sc);
					break;
				}

				case 5: {
					System.out.println("\n═══════════════════════════════════════════════");
					System.out.println("💓💓💓 LIFE LINE MULTISPECIALITY HOSPITAL 💓💓💓");
					System.out.println("═══════════════════════════════════════════════");

					System.out.println("        🏥 Caring Beyond Boundaries 🏥        ");
					System.out.println("───────────────────────────────────────────────");

					System.out.println("\n💖 YOUR HEALTH IS OUR PRIORITY");
					System.out.println("🙏 Thank you for trusting us!");
					System.out.println("🩺 We are always here for your care");
					System.out.println("🌸 Take care... Get well soon!");

					System.out.println("\n───────────────────────────────────────────────");
					System.out.println("💓 24/7 Emergency Service Available 💓");
					System.out.println("⭐ Stay Safe   ⭐ Stay Healthy   ⭐ Stay Happy ⭐");
					System.out.println("═══════════════════════════════════════════════");
					System.out.println("           🌟 THANK YOU • VISIT AGAIN 🌟");
					System.out.println("═══════════════════════════════════════════════\n");
				}

				}
			}

		}

		else {
			System.out.println("❌ Invalid ID or Password 🔒");
			LifeLineMultiSpecility h1 = new LifeLineMultiSpecility();
			h1.adminlogin();
		}
	}

	public static void main(String[] args) {

		LifeLineMultiSpecility h1 = new LifeLineMultiSpecility();
		h1.adminlogin();
	}
}

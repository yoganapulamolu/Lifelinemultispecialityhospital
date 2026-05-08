package Lifelinehospital;

import java.io.*;
import java.util.*;

public class PatientOperations
{
	void patientmenu() 
	{
		Scanner sc = new Scanner(System.in);

		boolean choose = true;

		while (choose)
		{
			System.out.println("\n🏥 ===== Patient Menu ===== 🏥");
			System.out.println("1️⃣ Add Patient");
			System.out.println("2️⃣ View All Patients");
			System.out.println("3️⃣ Search Patient by ID");
			System.out.println("4️⃣ Exit ❌");
			System.out.print("👉 Enter your choice: ");
			int choice = sc.nextInt();

			switch (choice)
			{
			case 1:
				Addpatient(sc);
				break;
			case 2:
				Viewpatient();
				break;
			case 3:
				Searchpatient(sc);
				break;

			case 4:
				System.out.println("👋 Exiting program...");
				choose = false;
				return;

			default:
				System.out.println("⚠️ Invalid choice !");
			}

		}

		sc.close();
	}

	public static void Addpatient(Scanner sc)
	{
		try 
		{
			FileWriter fw = new FileWriter("patient.txt", true);
			BufferedWriter bw = new BufferedWriter(fw);

			System.out.print("🆔 Enter ID: ");
			int id = sc.nextInt();
			sc.nextLine();

			
			System.out.print("👤 Enter Name: ");
			String name = sc.nextLine();
			

			
			System.out.print("📞 Enter Phone Number: ");
			long phone  = sc.nextLong();
			
			System.out.print("🤒 Enter disease: ");
			String disease = sc.nextLine();
			sc.nextLine();
			
			
			System.out.print("🎂 Enter Age: ");
			int age = sc.nextInt();
			

			System.out.print("🏠 Enter Address: ");
			String address = sc.nextLine();
			sc.nextLine();

			
			System.out.print("⚖️ Enter Weight: ");
			double weight = sc.nextDouble();

		
			String record = "Id:" + id + ",Name:" + name + ", Phone :" + phone + ",Age :" + age + ", Disease:" + disease
					+

					",Address: " + address + ",Weight:" + weight;
			bw.write(record);
			bw.newLine();
			bw.close();

			System.out.println("✅ Patient added successfully!");

		} 
		catch (IOException e)
		{
			System.out.println("❌ Error writing to file!");;
		}
	}

	public static void Viewpatient()
	{
		try 
		{
			FileReader fr = new FileReader("patient.txt");
			BufferedReader br = new BufferedReader(fr);

			String line;

			System.out.println("\n📋 --- Patient Records --- 📋");
			while ((line = br.readLine()) != null) {
				System.out.println(line);
			}

			br.close();

		}
		catch (IOException e)
		{
			System.out.println("❌ Error reading file!");
		}
	}

	public static void Searchpatient(Scanner sc)
	{
		System.out.print("🔍 Enter Patient ID to search: ");

		int searchid = sc.nextInt();

		boolean found = false;

		try 
		{
			FileReader fr = new FileReader("patient.txt");
			BufferedReader br = new BufferedReader(fr);

			String line;

			while ((line = br.readLine()) != null) 
			{
				if (line.contains("Id:" + searchid)) 
				{
					
					System.out.println("✅ Patient Found:");
					System.out.println(line);
					found = true;
					break;
				}
			}

			br.close();

			if (!found) 
			{
				System.out.println("❌ Patient not found!");
			}

		} 
		catch (IOException e)
{
			System.out.println("❌ Error reading file!");
		}
	}
}

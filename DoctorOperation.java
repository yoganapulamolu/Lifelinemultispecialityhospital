package Lifelinehospital;

import java.io.*;
import java.util.*;

public class DoctorOperation 
{
    void doctormenu()
    {
        Scanner sc = new Scanner(System.in);
        int choice;

        do 
        {
            System.out.println("\n👨‍⚕️ ===== DOCTOR MODULE ===== 👩‍⚕️");
            System.out.println("1️⃣ View All Doctors");
            System.out.println("2️⃣ Search Doctor");
            System.out.println("3️⃣ Exit");
            System.out.print("👉 Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();   // IMPORTANT (fix for input issue)

            switch (choice)
            {
                case 1:
                    ViewDoctors();
                    break;

                case 2:
                    SearchDoctor(sc);   // pass scanner
                    break;

                case 3:
                    System.out.println("🚪 Exiting Doctor Module...");
                    break;

                default:
                    System.out.println("❌ Invalid Choice!");
            }

        } 
        while (choice != 3);
    }


    // VIEW DOCTORS FROM FILE
    static void ViewDoctors()
    {
        System.out.println("\n📋 --- Doctor List --- 📋");

        try
        {
            FileReader fr = new FileReader("Doctor.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;

            while ((line = br.readLine()) != null)
            {
                String[] data = line.split(",");

                System.out.println("🆔 " + data[0] +
                        "  👨‍⚕️ Name: " + data[1] +
                        "  🏥 Specialization: " + data[2]);
            }

            br.close();
        }
        catch (Exception e)
        {
            System.out.println("❌ File Error!");
        }
    }


    // SEARCH DOCTOR USING SWITCH CASE
    static void SearchDoctor(Scanner sc)
    {
        System.out.println("\n🔍 ***** SEARCH DOCTOR ***** 🔍");
        System.out.print("👉 Enter Doctor name: ");

        String name = sc.nextLine().toLowerCase();

        switch (name)
        {
            case "vani":
                System.out.println("Doctor Found: ID 101 - Cardiologist");
                break;

            case "bala":
                System.out.println("Doctor Found: ID 102 - Neurologist");
                break;

            case "yogana":
                System.out.println("Doctor Found: ID 103 - Pediatrician");
                break;

            case "sruthi":
                System.out.println("Doctor Found: ID 104 - Dermatologist");
                break;

            case "pravallika":
                System.out.println("Doctor Found: ID 105 - Orthopedic");
                break;

            case "chaithanya":
                System.out.println("Doctor Found: ID 106 - Gynecologist");
                break;

            case "swami":
                System.out.println("Doctor Found: ID 107 - ENT");
                break;

            case "rishi":
                System.out.println("Doctor Found: ID 108 - Dentist");
                break;

            case "bindhu":
                System.out.println("Doctor Found: ID 109 - Psychiatrist");
                break;

            case "sasikanth":
                System.out.println("Doctor Found: ID 110 - General Physician");
                break;

            default:
                System.out.println("❌ Doctor Not Found!");
        }
    }


    // SAVE FIXED DOCTORS TO FILE
    static void saveDoctorsToFile()
    {
        try
        {
            FileWriter fw = new FileWriter("Doctor.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("101,Dr. Vani,Cardiologist\n");
            bw.write("102,Dr. Bala,Neurologist\n");
            bw.write("103,Dr. Yogana,Pediatrician\n");
            bw.write("104,Dr. Sruthi,Dermatologist\n");
            bw.write("105,Dr. Pravallika,Orthopedic\n");
            bw.write("106,Dr. Chaithanya,Gynecologist\n");
            bw.write("107,Dr. Swami,ENT\n");
            bw.write("108,Dr. Rishi,Dentist\n");
            bw.write("109,Dr. Bindhu,Psychiatrist\n");
            bw.write("110,Dr. Sasikanth,General Physician\n");

            bw.close();
        }
        catch (Exception e)
        {
            System.out.println("❌ Error saving doctors!");
        }
    }
}
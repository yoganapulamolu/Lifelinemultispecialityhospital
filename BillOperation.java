package Lifelinehospital;
import java.io.*;
import java.util.*;


public class BillOperation
{
static Scanner sc=new Scanner(System.in);
	
void generateBill(Scanner sc) 
{
    final double OP_FEE = 300;   

    System.out.print("🧾 Enter Patient ID for Bill: ");
    int searchid = sc.nextInt();
    sc.nextLine();

    boolean patientFound = false;

    try
    {
        // ---------------- PATIENT SEARCH ----------------
        FileReader fr = new FileReader("patient.txt");
        BufferedReader br = new BufferedReader(fr);

        String patientLine = null;
        String line;

        while ((line = br.readLine()) != null)
        {
            if (line.contains("Id:" + searchid))
            {
                patientFound = true;
                patientLine = line;
                break;
            }
        }

        br.close();

        if (!patientFound)
        {
            System.out.println("❌ Patient not found!");
            return;
        }

        System.out.println("\n👤 Patient Details:");
        System.out.println(patientLine);

        // ---------------- DOCTOR SEARCH ----------------
        System.out.print("\n👨‍⚕️ Enter Doctor ID: ");
        String doctorId = sc.nextLine();

        FileReader dfr = new FileReader("Doctor.txt");
        BufferedReader dbr = new BufferedReader(dfr);

        boolean doctorFound = false;
        String doctorLine = null;

        while ((line = dbr.readLine()) != null)
        {
            if (line.contains(doctorId + ","))
            {
                doctorFound = true;
                doctorLine = line;
                break;
            }
        }

        dbr.close();

        if (!doctorFound)
        {
            System.out.println("❌ Doctor not found!");
            return;
        }

        System.out.println("\n👨‍⚕️ Doctor Details:");
        System.out.println(doctorLine);

        // ---------------- BILL CALCULATION ----------------
        System.out.println("\n💰 Fixed OP Fee: ₹" + OP_FEE);
        
        System.out.print("💊 Enter Medicine Charges: ");
        double medicine = sc.nextDouble();

        double total = OP_FEE + medicine;

        FileWriter fw = new FileWriter("bill.txt", true);
        BufferedWriter bw = new BufferedWriter(fw);

        bw.write("🏥 ------ Hospital Bill ------ 🏥");
        bw.newLine();
        bw.write("👤 Patient: " + patientLine);
        bw.newLine();
        bw.write("👨‍⚕️ Doctor: " + doctorLine);
        bw.newLine();
        bw.write("💊 OP Fee: ₹" + OP_FEE);
        bw.newLine();
        bw.write("🧾 Medicine: ₹" + medicine);
        bw.newLine();
        bw.write("💰 Total: ₹" + total);
        bw.newLine();
        bw.write("------------------------------");
        bw.newLine();
        bw.newLine();

        bw.close();

        System.out.println("\n✅ Bill Generated Successfully!");
        System.out.println("💵 Total Amount = ₹" + total);
    }
    catch (IOException e)
    {
        System.out.println("⚠️ Error generating bill!");
    }
}
}

	    

	    
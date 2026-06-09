import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        System.out.println("=========================================");
        System.out.println("   SMART HOSPITAL MANAGEMENT SYSTEM");
        System.out.println("   PAF-IAST | OOP Lab Project | 2025");
        System.out.println("=========================================");
        System.out.println("\nChoose mode:");
        System.out.println("  1. Web UI  (opens browser dashboard)");
        System.out.println("  2. CLI     (terminal menu)");
        System.out.print("Enter choice: ");

        Scanner sc = new Scanner(System.in);
        String choice = sc.nextLine().trim();

        if (choice.equals("1")) {
            System.out.println("\nStarting Web Server...");
            RestServer.start();
            System.out.println("\nOpen your browser: http://localhost:8080");
            System.out.println("Press ENTER to stop the server.");
            sc.nextLine();
        } else {
            runCLI(sc);
        }
        sc.close();
    }

    // ── Full CLI (same as before) ──────────────────────────────────
    static Hospital hospital = Hospital.getInstance();

    static void runCLI(Scanner sc) {
        boolean running = true;
        while (running) {
            showMainMenu();
            int choice = readInt(sc, "Enter choice: ");
            switch (choice) {
                case 1:  patientMenu(sc);              break;
                case 2:  doctorMenu(sc);               break;
                case 3:  nurseMenu(sc);                break;
                case 4:  appointmentMenu(sc);          break;
                case 5:  medicalRecordMenu(sc);        break;
                case 6:  billingMenu(sc);              break;
                case 7:  hospital.showDashboard();     break;
                case 8:  aiMenu(sc);                   break;
                case 0:  System.out.println("Goodbye!"); running = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    static void showMainMenu() {
        System.out.println("\n======= MAIN MENU =======");
        System.out.println("1. Patient Management");
        System.out.println("2. Doctor Management");
        System.out.println("3. Nurse Management");
        System.out.println("4. Appointment Management");
        System.out.println("5. Medical Records");
        System.out.println("6. Billing");
        System.out.println("7. Dashboard");
        System.out.println("8. AI Assistant");
        System.out.println("0. Exit");
        System.out.println("=========================");
    }

    static void patientMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- PATIENT MENU --");
            System.out.println("1. Add Patient  2. View All  3. Search  0. Back");
            int ch = readInt(sc, "Choice: ");
            switch (ch) {
                case 1: addPatient(sc);  break;
                case 2: hospital.showAllPatients(); break;
                case 3: { String id = readText(sc,"Patient ID: "); Patient p = hospital.findPatient(id); if(p==null) System.out.println("Not found."); else p.showInfo(); break; }
                case 0: back=true; break;
            }
        }
    }

    static void addPatient(Scanner sc) {
        String id = hospital.newPatientId();
        String name  = readText(sc,"Name: "); int age = readInt(sc,"Age: ");
        String phone = readText(sc,"Phone: "); String bg = readText(sc,"Blood Group: ");
        Patient p = new Patient(id, name, age, phone, bg);
        hospital.addPatient(p);
        System.out.println("Patient added: " + id);
    }

    static void doctorMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- DOCTOR MENU --");
            System.out.println("1. Add Doctor  2. View All  3. Prescribe  0. Back");
            int ch = readInt(sc, "Choice: ");
            switch (ch) {
                case 1: addDoctor(sc);  break;
                case 2: hospital.showAllDoctors(); break;
                case 3: prescribe(sc); break;
                case 0: back=true; break;
            }
        }
    }

    static void addDoctor(Scanner sc) {
        String id = hospital.newDoctorId();
        String name = readText(sc,"Name: "); int age = readInt(sc,"Age: ");
        String phone = readText(sc,"Phone: "); String dept = readText(sc,"Dept: ");
        double sal = readDouble(sc,"Salary: "); String spec = readText(sc,"Spec: ");
        double fee = readDouble(sc,"Fee: ");
        hospital.addDoctor(new Doctor(id, name, age, phone, dept, sal, spec, fee));
        System.out.println("Doctor added: " + id);
    }

    static void prescribe(Scanner sc) {
        String dId = readText(sc,"Doctor ID: "); String pId = readText(sc,"Patient ID: ");
        Doctor d = hospital.findDoctor(dId); Patient p = hospital.findPatient(pId);
        if (d==null||p==null) { System.out.println("Not found."); return; }
        String med = readText(sc,"Medicine: ");
        d.prescribe(p, med);
    }

    static void nurseMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- NURSE MENU -- 1.Add  2.View  0.Back");
            int ch = readInt(sc,"Choice: ");
            switch(ch) {
                case 1: String id=hospital.newNurseId(); String name=readText(sc,"Name: ");
                    int age=readInt(sc,"Age: "); String phone=readText(sc,"Phone: ");
                    String dept=readText(sc,"Dept: "); double sal=readDouble(sc,"Salary: ");
                    String ward=readText(sc,"Ward: "); String shift=readText(sc,"Shift: ");
                    hospital.addNurse(new Nurse(id,name,age,phone,dept,sal,ward,shift));
                    System.out.println("Nurse added: "+id); break;
                case 2: hospital.showAllNurses(); break;
                case 0: back=true; break;
            }
        }
    }

    static void appointmentMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- APPOINTMENT MENU -- 1.Book  2.View  3.Cancel  0.Back");
            int ch = readInt(sc,"Choice: ");
            switch(ch) {
                case 1: String id=hospital.newAppointmentId();
                    String pn=readText(sc,"Patient Name: "); String dn=readText(sc,"Doctor Name: ");
                    String date=readText(sc,"Date: "); String time=readText(sc,"Time: ");
                    String reason=readText(sc,"Reason: ");
                    Appointment a=new Appointment(id,pn,dn,date,time,reason); a.confirm();
                    hospital.addAppointment(a); break;
                case 2: hospital.showAllAppointments(); break;
                case 3: String aid=readText(sc,"Appointment ID: ");
                    Appointment appt=hospital.findAppointment(aid);
                    if(appt==null) System.out.println("Not found."); else appt.cancel(); break;
                case 0: back=true; break;
            }
        }
    }

    static void medicalRecordMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- RECORDS -- 1.Add  2.View by Patient  0.Back");
            int ch = readInt(sc,"Choice: ");
            switch(ch) {
                case 1: String id=hospital.newRecordId();
                    String pn=readText(sc,"Patient Name: "); String dn=readText(sc,"Doctor Name: ");
                    String diag=readText(sc,"Diagnosis: "); String pres=readText(sc,"Prescription: ");
                    String date=readText(sc,"Date: ");
                    hospital.addRecord(new MedicalRecord(id,pn,dn,diag,pres,date)); break;
                case 2: String name=readText(sc,"Patient Name: "); hospital.showRecordsByPatient(name); break;
                case 0: back=true; break;
            }
        }
    }

    static void billingMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- BILLING -- 1.Create  2.Pay  3.View All  0.Back");
            int ch = readInt(sc,"Choice: ");
            switch(ch) {
                case 1: String id=hospital.newBillId(); String pn=readText(sc,"Patient: ");
                    double cf=readDouble(sc,"Consult Fee: "); double mc=readDouble(sc,"Medicine: ");
                    double oc=readDouble(sc,"Other: ");
                    Bill b=new Bill(id,pn,cf); b.setMedicineCost(mc); b.setOtherCharges(oc);
                    hospital.addBill(b); b.showBill(); break;
                case 2: String bid=readText(sc,"Bill ID: "); Bill bill=hospital.findBill(bid);
                    if(bill==null) System.out.println("Not found."); else bill.pay(); break;
                case 3: hospital.showAllBills(); break;
                case 0: back=true; break;
            }
        }
    }

    static void aiMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- AI ASSISTANT -- 1.Symptom Check  2.Risk Alert  0.Back");
            int ch = readInt(sc,"Choice: ");
            switch(ch) {
                case 1: String s=readText(sc,"Symptoms: ");
                    System.out.println(AIEngine.checkSymptoms(s)); break;
                case 2: String name=readText(sc,"Patient Name: "); int age=readInt(sc,"Age: ");
                    String bg=readText(sc,"Blood Group: "); String disease=readText(sc,"Disease: ");
                    System.out.println(AIEngine.assessRisk(name,age,bg,disease)); break;
                case 0: back=true; break;
            }
        }
    }

    static String readText(Scanner sc, String p) { System.out.print(p); return sc.nextLine(); }
    static int readInt(Scanner sc, String p) {
        while(true) { System.out.print(p); try { return Integer.parseInt(sc.nextLine()); } catch(Exception e) { System.out.println("Enter a number."); } }
    }
    static double readDouble(Scanner sc, String p) {
        while(true) { System.out.print(p); try { return Double.parseDouble(sc.nextLine()); } catch(Exception e) { System.out.println("Enter a number."); } }
    }
}

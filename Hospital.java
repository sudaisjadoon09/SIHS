import java.util.List;
// =====================================================
// OOP CONCEPT: SINGLETON DESIGN PATTERN
// =====================================================
// Singleton = only ONE object of this class can ever exist
// Think of it like the hospital itself — there is only ONE hospital
// We use this to store all our data in one place

import java.util.ArrayList;

public class Hospital {

    // ---- SINGLETON SETUP ----
    // Step 1: Make ONE private static instance
    private static Hospital instance;

    // Step 2: Make constructor PRIVATE so no one can do: new Hospital()
    private Hospital() {
        // initialize all lists when hospital is created
        patients       = new ArrayList<>();
        doctors        = new ArrayList<>();
        nurses         = new ArrayList<>();
        appointments   = new ArrayList<>();
        records        = new ArrayList<>();
        bills          = new ArrayList<>();
        loadSampleData();
        System.out.println("Hospital System Started!");
    }

    // Step 3: One public method to get the single instance
    // If it doesn't exist yet, create it. Otherwise return existing one.
    public static Hospital getInstance() {
        if (instance == null) {
            instance = new Hospital();  // created only once!
        }
        return instance;    // always returns the same object
    }
    // ---- END SINGLETON ----

    // ---- DATA STORAGE ----
    private ArrayList<Patient>       patients;
    private ArrayList<Doctor>        doctors;
    private ArrayList<Nurse>         nurses;
    private ArrayList<Appointment>   appointments;
    private ArrayList<MedicalRecord> records;
    private ArrayList<Bill>          bills;

    // counters to auto-generate IDs
    private int patientCount     = 1;
    private int doctorCount      = 1;
    private int nurseCount       = 1;
    private int appointmentCount = 1;
    private int recordCount      = 1;
    private int billCount        = 1;

    // ---- ID GENERATORS ----
    public String newPatientId()     { return "P-" + (patientCount++);     }
    public String newDoctorId()      { return "D-" + (doctorCount++);      }
    public String newNurseId()       { return "N-" + (nurseCount++);       }
    public String newAppointmentId() { return "A-" + (appointmentCount++); }
    public String newRecordId()      { return "R-" + (recordCount++);      }
    public String newBillId()        { return "B-" + (billCount++);        }

    // =====================
    //  PATIENT METHODS
    // =====================
    public void addPatient(Patient p) {
        patients.add(p);
        System.out.println("Patient added: " + p.getName());
    }

    public Patient findPatient(String id) {
        for (Patient p : patients) {        // loop through all patients
            if (p.getId().equals(id)) {     // if ID matches
                return p;                   // return that patient
            }
        }
        return null;    // not found
    }

    public void showAllPatients() {
        if (patients.size() == 0) {
            System.out.println("No patients registered.");
            return;
        }
        System.out.println("\n===== ALL PATIENTS (" + patients.size() + ") =====");
        for (Patient p : patients) {
            System.out.println("  " + p.getId() + " | " + p.getName()
                    + " | Age: " + p.getAge() + " | " + p.getDisease());
        }
    }

    // =====================
    //  DOCTOR METHODS
    // =====================
    public void addDoctor(Doctor d) {
        doctors.add(d);
        System.out.println("Doctor added: Dr. " + d.getName());
    }

    public Doctor findDoctor(String id) {
        for (Doctor d : doctors) {
            if (d.getStaffId().equals(id)) return d;
        }
        return null;
    }

    public void showAllDoctors() {
        if (doctors.size() == 0) {
            System.out.println("No doctors registered.");
            return;
        }
        System.out.println("\n===== ALL DOCTORS (" + doctors.size() + ") =====");
        for (Doctor d : doctors) {
            System.out.println("  " + d.getStaffId() + " | Dr. " + d.getName()
                    + " | " + d.getSpecialization()
                    + " | Fee: Rs." + d.getConsultationFee()
                    + " | " + (d.isAvailable() ? "Available" : "Busy"));
        }
    }

    // =====================
    //  NURSE METHODS
    // =====================
    public void addNurse(Nurse n) {
        nurses.add(n);
        System.out.println("Nurse added: " + n.getName());
    }

    public void showAllNurses() {
        if (nurses.size() == 0) { System.out.println("No nurses registered."); return; }
        System.out.println("\n===== ALL NURSES (" + nurses.size() + ") =====");
        for (Nurse n : nurses) {
            System.out.println("  " + n.getStaffId() + " | " + n.getName()
                    + " | Ward: " + n.getWard() + " | Shift: " + n.getShift());
        }
    }

    // ========================
    //  APPOINTMENT METHODS
    // ========================
    public void addAppointment(Appointment a) {
        appointments.add(a);
    }

    public Appointment findAppointment(String id) {
        for (Appointment a : appointments) {
            if (a.getAppointmentId().equals(id)) return a;
        }
        return null;
    }

    public void showAllAppointments() {
        if (appointments.size() == 0) { System.out.println("No appointments."); return; }
        System.out.println("\n===== ALL APPOINTMENTS (" + appointments.size() + ") =====");
        for (Appointment a : appointments) {
            System.out.println("  " + a.getAppointmentId() + " | " + a.getPatientName()
                    + " -> Dr." + a.getDoctorName()
                    + " | " + a.getDate() + " | " + a.getStatus());
        }
    }

    // ==========================
    //  MEDICAL RECORD METHODS
    // ==========================
    public void addRecord(MedicalRecord r) { records.add(r); }

    public void showRecordsByPatient(String patientName) {
        boolean found = false;
        System.out.println("\n===== RECORDS FOR: " + patientName + " =====");
        for (MedicalRecord r : records) {
            if (r.getPatientName().equalsIgnoreCase(patientName)) {
                r.showInfo();
                found = true;
            }
        }
        if (!found) System.out.println("No records found.");
    }

    // =====================
    //  BILL METHODS
    // =====================
    public void addBill(Bill b)  { bills.add(b); }

    public Bill findBill(String billId) {
        for (Bill b : bills) {
            if (b.getBillId().equals(billId)) return b;
        }
        return null;
    }

    public void showAllBills() {
        if (bills.size() == 0) { System.out.println("No bills."); return; }
        System.out.println("\n===== ALL BILLS (" + bills.size() + ") =====");
        for (Bill b : bills) {
            System.out.println("  " + b.getBillId() + " | " + b.isPaid());
        }
    }

    // =====================
    //  DASHBOARD
    // =====================
    public void showDashboard() {
        System.out.println("\n========== HOSPITAL DASHBOARD ==========");
        System.out.println("  Total Patients     : " + patients.size());
        System.out.println("  Total Doctors      : " + doctors.size());
        System.out.println("  Total Nurses       : " + nurses.size());
        System.out.println("  Total Appointments : " + appointments.size());
        System.out.println("  Total Records      : " + records.size());
        System.out.println("  Total Bills        : " + bills.size());
        System.out.println("=========================================");
    }

    // =====================
    //  SAMPLE DATA
    // =====================
    private void loadSampleData() {
        // Add 2 sample doctors
        Doctor d1 = new Doctor("D-1","Ali Hassan", 45, "0311-1234567",
                "Cardiology", 150000, "Cardiologist", 2500);
        Doctor d2 = new Doctor("D-2","Sara Ahmed", 38, "0322-7654321",
                "Neurology", 140000, "Neurologist", 3000);
        doctors.add(d1);
        doctors.add(d2);

        // Add 1 sample nurse
        Nurse n1 = new Nurse("N-1","Ayesha Khan", 30, "0333-1112222",
                "General Ward", 60000, "Ward A", "MORNING");
        nurses.add(n1);

        // Add 2 sample patients
        Patient p1 = new Patient("P-1","Fatima Khan", 28, "0345-9876543", "B+");
        Patient p2 = new Patient("P-2","Ahmed Raza",  55, "0356-1234321", "O-");
        p2.setDisease("High Blood Pressure");
        patients.add(p1);
        patients.add(p2);
    }

    // ── Extra getters needed by RestServer ──────────────────────────
    public List<Patient>       getAllPatients()     { return patients;     }
    public List<Doctor>        getAllDoctors()      { return doctors;      }
    public List<Nurse>         getAllNurses()       { return nurses;       }
    public List<Appointment>   getAllAppointments() { return appointments; }
    public List<MedicalRecord> getAllRecords()      { return records;      }
    public List<Bill>          getAllBills()        { return bills;        }

    public int getPatientCount()     { return patients.size();     }
    public int getDoctorCount()      { return doctors.size();      }
    public int getNurseCount()       { return nurses.size();       }
    public int getAppointmentCount() { return appointments.size(); }
    public int getRecordCount()      { return records.size();      }
    public int getBillCount()        { return bills.size();        }
}

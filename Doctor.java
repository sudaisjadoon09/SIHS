// =====================================================
// OOP CONCEPT: INHERITANCE + POLYMORPHISM
// =====================================================
// Doctor extends Staff, which extends Person
// Doctor inherits: name, age, phone (from Person)
//                  staffId, salary, department (from Staff)
// Doctor ADDS: specialization, consultationFee

public class Doctor extends Staff {

    private String specialization;   // e.g. "Cardiologist", "Neurologist"
    private double consultationFee;
    private boolean available;       // is the doctor free to take patients?

    // CONSTRUCTOR
    public Doctor(String staffId, String name, int age, String phone,
                  String department, double salary,
                  String specialization, double consultationFee) {
        super(staffId, name, age, phone, department, salary); // Staff constructor
        this.specialization  = specialization;
        this.consultationFee = consultationFee;
        this.available       = true;   // doctor starts as available
    }

    // POLYMORPHISM: Doctor's own version of showInfo()
    @Override
    public void showInfo() {
        System.out.println("-------- DOCTOR INFO --------");
        System.out.println("Staff ID      : " + getStaffId());
        System.out.println("Name          : Dr. " + getName());
        System.out.println("Specialization: " + specialization);
        System.out.println("Department    : " + getDepartment());
        System.out.println("Consult Fee   : Rs. " + consultationFee);
        System.out.println("Phone         : " + getPhone());
        System.out.println("Available     : " + (available ? "Yes" : "No"));
        System.out.println("-----------------------------");
    }

    // Doctor-specific method
    public void prescribe(Patient patient, String medicine) {
        patient.addMedicine(medicine);
        patient.addCharge(consultationFee);
        System.out.println("Dr. " + getName() + " prescribed " + medicine
                           + " to " + patient.getName());
    }

    // GETTERS
    public String  getSpecialization()  { return specialization;  }
    public double  getConsultationFee() { return consultationFee; }
    public boolean isAvailable()        { return available;       }

    // SETTERS
    public void setAvailable(boolean available)         { this.available      = available;     }
    public void setSpecialization(String specialization){ this.specialization = specialization;}
}

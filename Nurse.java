// =====================================================
// OOP CONCEPT: INHERITANCE + POLYMORPHISM
// =====================================================
// Nurse also extends Staff — same parent as Doctor
// This shows how one parent class (Staff) can have
// MANY different child classes

public class Nurse extends Staff {

    private String ward;    // which ward the nurse works in
    private String shift;   // MORNING, EVENING, or NIGHT

    // CONSTRUCTOR
    public Nurse(String staffId, String name, int age, String phone,
                 String department, double salary, String ward, String shift) {
        super(staffId, name, age, phone, department, salary);
        this.ward  = ward;
        this.shift = shift;
    }

    // POLYMORPHISM: Nurse's own version of showInfo()
    // Same method name as Doctor.showInfo() — different output
    @Override
    public void showInfo() {
        System.out.println("-------- NURSE INFO --------");
        System.out.println("Staff ID  : " + getStaffId());
        System.out.println("Name      : " + getName());
        System.out.println("Ward      : " + ward);
        System.out.println("Shift     : " + shift);
        System.out.println("Dept      : " + getDepartment());
        System.out.println("Phone     : " + getPhone());
        System.out.println("----------------------------");
    }

    // Nurse-specific method
    public void attendPatient(Patient patient) {
        System.out.println("Nurse " + getName() + " is attending patient: " + patient.getName());
    }

    // GETTERS
    public String getWard()  { return ward;  }
    public String getShift() { return shift; }

    // SETTERS
    public void setWard(String ward)   { this.ward  = ward;  }
    public void setShift(String shift) { this.shift = shift; }
}

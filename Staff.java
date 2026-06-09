// =====================================================
// OOP CONCEPT: ABSTRACT CLASS + INHERITANCE CHAIN
// =====================================================

public abstract class Staff extends Person {

    private String staffId;
    private String department;
    private double salary;

    // CONSTRUCTOR
    // We call super(name, age, phone) to set Person's fields
    public Staff(String staffId, String name, int age, String phone,
                 String department, double salary) {
        super(name, age, phone);       // sets Person fields
        this.staffId    = staffId;
        this.department = department;
        this.salary     = salary;
    }

    // abstract method — Doctor and Nurse must each write their own version
    public abstract void showInfo();

    // This method is shared by ALL staff — not abstract
    public void showSalary() {
        System.out.println(getName() + "'s Salary: Rs. " + salary);
    }

    // GETTERS
    public String getStaffId()    { return staffId;    }
    public String getDepartment() { return department; }
    public double getSalary()     { return salary;     }

    // SETTERS
    public void setSalary(double salary)        { this.salary     = salary;     }
    public void setDepartment(String department){ this.department = department; }
}

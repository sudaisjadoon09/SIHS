// =====================================================
// OOP CONCEPT: INHERITANCE + POLYMORPHISM
// =====================================================


import java.util.ArrayList;  // ArrayList 

public class Patient extends Person {   

    // Patient's OWN fields (in addition to Person's fields)
    private String id;
    private String bloodGroup;
    private String disease;
    private double billAmount;
    private ArrayList<String> medicines;  

    // CONSTRUCTOR
    public Patient(String id, String name, int age, String phone, String bloodGroup) {
        super(name, age, phone);  // "super()" calls Person's constructor first
        this.id          = id;
        this.bloodGroup  = bloodGroup;
        this.disease     = "Not diagnosed";
        this.billAmount  = 0.0;
        this.medicines   = new ArrayList<>();
    }

    @Override   
    public void showInfo() {
        System.out.println("-------- PATIENT INFO --------");
        System.out.println("ID         : " + id);
        System.out.println("Name       : " + getName());   // getName() from Person
        System.out.println("Age        : " + getAge());
        System.out.println("Phone      : " + getPhone());
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Disease    : " + disease);
        System.out.println("Bill       : Rs. " + billAmount);
        System.out.println("------------------------------");
    }

    // Method to add a medicine to the list
    public void addMedicine(String medicine) {
        medicines.add(medicine);
        System.out.println("Medicine added: " + medicine);
    }

    // Method to add charges to the bill
    public void addCharge(double amount) {
        billAmount += amount;   // += means: billAmount = billAmount + amount
    }

    // Show all medicines
    public void showMedicines() {
        if (medicines.size() == 0) {
            System.out.println("No medicines prescribed yet.");
            return;
        }
        System.out.println("Medicines for " + getName() + ":");
        for (int i = 0; i < medicines.size(); i++) {
            System.out.println("  " + (i+1) + ". " + medicines.get(i));
        }
    }

    // GETTERS
    public String getId()          { return id;          }
    public String getBloodGroup()  { return bloodGroup;  }
    public String getDisease()     { return disease;     }
    public double getBillAmount()  { return billAmount;  }

    // SETTERS
    public void setDisease(String disease)       { this.disease    = disease;   }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup;}
}

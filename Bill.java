// =====================================================
// BILL — simple class (Encapsulation)
// =====================================================
public class Bill {

    private String billId;
    private String patientName;
    private double consultationFee;
    private double medicineCost;
    private double otherCharges;
    private boolean isPaid;

    // CONSTRUCTOR
    public Bill(String billId, String patientName, double consultationFee) {
        this.billId          = billId;
        this.patientName     = patientName;
        this.consultationFee = consultationFee;
        this.medicineCost    = 0.0;
        this.otherCharges    = 0.0;
        this.isPaid          = false;
    }

    // Calculate total
    public double getTotal() {
        return consultationFee + medicineCost + otherCharges;
    }

    // Mark as paid
    public void pay() {
        isPaid = true;
        System.out.println("Bill " + billId + " PAID. Total: Rs. " + getTotal());
    }

    // Show bill like a real receipt
    public void showBill() {
        System.out.println("========= HOSPITAL BILL =========");
        System.out.println("Bill ID         : " + billId);
        System.out.println("Patient         : " + patientName);
        System.out.println("---------------------------------");
        System.out.println("Consultation Fee: Rs. " + consultationFee);
        System.out.println("Medicine Cost   : Rs. " + medicineCost);
        System.out.println("Other Charges   : Rs. " + otherCharges);
        System.out.println("---------------------------------");
        System.out.println("TOTAL           : Rs. " + getTotal());
        System.out.println("Status          : " + (isPaid ? "PAID" : "UNPAID"));
        System.out.println("=================================");
    }

    // GETTERS
    public String  getBillId()     { return billId;  }
    public double  getTotal2()     { return getTotal(); }
    public boolean isPaid()        { return isPaid;  }

    // SETTERS
    public void setMedicineCost(double cost)   { this.medicineCost  = cost;   }
    public void setOtherCharges(double charges){ this.otherCharges  = charges;}

    public String getPatientName() { return patientName; }
}

// Added getter


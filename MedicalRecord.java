// =====================================================
// MEDICAL RECORD — simple class (Encapsulation)
// =====================================================
public class MedicalRecord {

    private String recordId;
    private String patientName;
    private String doctorName;
    private String diagnosis;
    private String prescription;
    private String date;

    // CONSTRUCTOR
    public MedicalRecord(String recordId, String patientName, String doctorName,
                         String diagnosis, String prescription, String date) {
        this.recordId     = recordId;
        this.patientName  = patientName;
        this.doctorName   = doctorName;
        this.diagnosis    = diagnosis;
        this.prescription = prescription;
        this.date         = date;
    }

    // Show record
    public void showInfo() {
        System.out.println("------ MEDICAL RECORD ------");
        System.out.println("Record ID   : " + recordId);
        System.out.println("Patient     : " + patientName);
        System.out.println("Doctor      : Dr. " + doctorName);
        System.out.println("Date        : " + date);
        System.out.println("Diagnosis   : " + diagnosis);
        System.out.println("Prescription: " + prescription);
        System.out.println("----------------------------");
    }

    // GETTERS
    public String getRecordId()    { return recordId;    }
    public String getPatientName() { return patientName; }
    public String getDiagnosis()   { return diagnosis;   }
}

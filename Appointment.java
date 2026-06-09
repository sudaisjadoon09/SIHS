// =====================================================
// OOP CONCEPT: ENCAPSULATION (simple class)


public class Appointment {

    private String appointmentId;
    private String patientName;
    private String doctorName;
    private String date;
    private String time;
    private String status;
    private String reason;

    // CONSTRUCTOR
    public Appointment(String appointmentId, String patientName,
                       String doctorName, String date, String time, String reason) {
        this.appointmentId = appointmentId;
        this.patientName   = patientName;
        this.doctorName    = doctorName;
        this.date          = date;
        this.time          = time;
        this.reason        = reason;
        this.status        = "PENDING";   // every new appointment starts as PENDING
    }

    // Methods to change status
    public void confirm() {
        status = "CONFIRMED";
        System.out.println("Appointment " + appointmentId + " CONFIRMED.");
    }

    public void cancel() {
        status = "CANCELLED";
        System.out.println("Appointment " + appointmentId + " CANCELLED.");
    }

    public void reschedule(String newDate, String newTime) {
        this.date = newDate;
        this.time = newTime;
        this.status = "CONFIRMED";
        System.out.println("Appointment rescheduled to: " + newDate + " at " + newTime);
    }

    // Show appointment details
    public void showInfo() {
        System.out.println("------ APPOINTMENT ------");
        System.out.println("ID      : " + appointmentId);
        System.out.println("Patient : " + patientName);
        System.out.println("Doctor  : Dr. " + doctorName);
        System.out.println("Date    : " + date);
        System.out.println("Time    : " + time);
        System.out.println("Reason  : " + reason);
        System.out.println("Status  : " + status);
        System.out.println("-------------------------");
    }

    // GETTERS
    public String getAppointmentId() { return appointmentId; }
    public String getPatientName()   { return patientName;   }
    public String getDoctorName()    { return doctorName;    }
    public String getDate()          { return date;          }
    public String getStatus()        { return status;        }

    // SETTER
    public void setStatus(String status) { this.status = status; }
}

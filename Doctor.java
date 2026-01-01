package DoctorApponitmentSystem;

public abstract class Doctor implements DoctorInterface {
    // Doctor knows appointmentId and consultationFee
// Doctor does  directly store symptoms
// Doctor accesses symptoms using patient reference
    private String appointmentId;
    private int consultationFee;
    private PatientInterface patient;

    public void bookAppointment(){
//       this.consultationFee=500;
        System.out.println("Appointment Booked for: "+patient.getSymptoms());
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(int consultationFee) {
        this.consultationFee = consultationFee;
    }

    public PatientInterface getPatient() {
        return patient;
    }

    public void setPatient(PatientInterface patient) {
        this.patient = patient;
    }

}

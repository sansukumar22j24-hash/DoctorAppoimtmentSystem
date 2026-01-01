package DoctorApponitmentSystem;

public class GeneralDoctor extends Doctor {
    // Doctor knows appointmentId and consultationFee
// Doctor  not directly to store symptoms
// Doctor access symptoms use patient reference
    public GeneralDoctor(){

    }
    public  GeneralDoctor(String appointmentId, int consultationFee){
        this.setAppointmentId(appointmentId);
        this.setConsultationFee(consultationFee);
    }

}

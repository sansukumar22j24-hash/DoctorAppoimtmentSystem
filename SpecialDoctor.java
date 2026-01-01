package DoctorApponitmentSystem;

public class SpecialDoctor extends Doctor implements SpecialDoctorInterface {

    public SpecialDoctor(){

    }
    public  SpecialDoctor(String appointmentId, int consultationFee){
        this.setAppointmentId(appointmentId);
       this.setConsultationFee(consultationFee);
    }

}

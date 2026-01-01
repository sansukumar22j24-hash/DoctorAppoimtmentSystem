package DoctorApponitmentSystem;

public class Patient implements PatientInterface {
    private String symptoms;
    private String doctorType;
    private DoctorInterface generalDoctor;
    private DoctorInterface specialDoctor;


// patient know symptoms and doctor type
// patient  not know fee , appointment id directly
// doctor objects with patient
    public Patient(){

    }
    public Patient(String symptoms,String  doctorType){
        this.symptoms=symptoms;
        this.doctorType=doctorType;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getDoctorType() {
        return doctorType;
    }

    public void setDoctorType(String doctorType) {
        this.doctorType = doctorType;
    }


    public DoctorInterface getGeneralDoctor() {
        return generalDoctor;
    }

    public void setGeneralDoctor(DoctorInterface generalDoctor) {
        this.generalDoctor = generalDoctor;
    }

    public DoctorInterface getSpecialDoctor() {
        return specialDoctor;
    }

    public void setSpecialDoctor(DoctorInterface specialDoctor) {
        this.specialDoctor = specialDoctor;
    }
}

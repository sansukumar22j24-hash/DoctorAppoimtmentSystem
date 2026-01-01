package DoctorApponitmentSystem;

import java.util.Scanner;
//importing the Scanner to use in our proram




/*
*
*
*
*
*
* */
public class Main {
    public void main(String [] args ){
//
        Scanner sc=new Scanner(System.in);
        //Using the Scanner we taking the input from the terminal
        PatientInterface patient1 =new Patient();
        // creating the object patient using new key word it allocates memory in the memeorymodel heap inside .
        System.out.println("Enter the Symptoms ");
        // calling the java to print the statement using the printfunction
        String symptoms1=sc.nextLine();
        //after getting the input from the terminal as string i store in the String variable
        System.out.println("Enter the doctorType ");
        // like before it also execute
        String doctorType1=sc.nextLine();
        // this line alsso
        // for stop our terminal we can use the close()

        patient1.setSymptoms(symptoms1);
        //setting the simptoms inthe patient1 using the setter method
        patient1.setDoctorType(doctorType1);
        // setting the doctortype in the patient1
        if(patient1.getDoctorType()=="General"){
            //if patient1 is satisfies then it c=ome inside this blokc and
         DoctorInterface generalDoctor= new GeneralDoctor("A011",200);
// it create the object using the new kew word and the constroctor iniialize its value by getting from the terminal
    generalDoctor.setPatient(patient1);
    //call ing the generalDoctor Contract and it ask what method i say setpatientm method then it again askme that what i want to pass then i pass the value of that or address but here i passing the address
    generalDoctor.bookAppointment();
    // general doctor i get the conterct of generaldoctor then i call the booAppointment
    generalDoctor.getPatient();
    //geting the patient from the conteract
    patient1.setGeneralDoctor(generalDoctor);
    //getting the address from the generaldoctor and going to the patient contract then it exposed the contract and o=i pick teh setgeneralDoctor cmethodand now i passed the addressof the doctor
    System.out.print("Consultation Fee:");
    // printing the statement
    System.out.println(patient1.getGeneralDoctor().getConsultationFee());
    //call the patient1 by the contract then geting the general Doctor and then getting the fee from the doctor
    System.out.print("AppointmentId:");
//Get and print appointment id from doctor object
    System.out.println(patient1.getGeneralDoctor().getAppointmentId());
}
else{
    DoctorInterface specialDoctor= new SpecialDoctor("A101",500);
            specialDoctor.setPatient(patient1);
            specialDoctor.bookAppointment();
            specialDoctor.getPatient();
            patient1.setSpecialDoctor(specialDoctor);
    System.out.print("Consultation Fee:");
    System.out.println(patient1.getSpecialDoctor().getConsultationFee());
    System.out.print("AppointmentId:");
    System.out.println(patient1.getSpecialDoctor().getAppointmentId());
}









        Scanner scn=new Scanner(System.in);
        System.out.println("Enter the Symptoms ");
        String symptoms2=sc.nextLine();
        System.out.println("Enter the doctorType ");
        String doctorType2=sc.nextLine();
//        patient2.setSymptoms(symptoms2);
//        patient2.setDoctorType(doctorType2);
        PatientInterface patient2 =new Patient(symptoms2,doctorType2);
        if(patient2.getDoctorType()=="General"){
            DoctorInterface generalDoctor= new GeneralDoctor("A102",200);
            generalDoctor.setPatient(patient1);
            generalDoctor.bookAppointment();
            generalDoctor.getPatient();
            patient2.setGeneralDoctor(generalDoctor);
            System.out.print("Consultation Fee:");
            System.out.println(patient2.getGeneralDoctor().getConsultationFee());
            System.out.print("AppointmentId:");
            System.out.println(patient2.getGeneralDoctor().getAppointmentId());
        }
        else{
            DoctorInterface specialDoctor= new SpecialDoctor("A202",500);
            specialDoctor.setPatient(patient2);
            specialDoctor.bookAppointment();
            specialDoctor.getPatient();
            patient2.setSpecialDoctor(specialDoctor);
            System.out.print("Consultation Fee:");
            System.out.println(patient2.getSpecialDoctor().getConsultationFee());
            System.out.print("AppointmentId:");
            System.out.println(patient2.getSpecialDoctor().getAppointmentId());
        }

    }
}

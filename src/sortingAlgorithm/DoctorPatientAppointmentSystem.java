package sortingAlgorithm;



class Patient{
    int id;
    String name;

    Patient(int id, String name){
        this.id = id;
        this.name = name;
    }
}

class AppointmentList{
    Patient[] patients = new Patient[10];
    int count=0;

    synchronized void addPatient(Patient p){

        while(count == 5){
            try{
                wait();
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }

        patients[count]=p;
        count++;

        System.out.println("Receptionist added patient → " + p.id + " : " + p.name);

        notifyAll();
    }

}

public class DoctorPatientAppointmentSystem {
    public static void main(String[] args) {

    }
}

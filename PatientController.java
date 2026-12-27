
package softwareengneeringproject;


public class PatientController {
    //Array with limite capacity to store patient information to test system
    private Patient[] patient = new Patient[100];
    private int count = 0;

    public Patient findByID(String nationalID) {
        for (int i = 0; i < count; i++) {
            if (patient[i].getId().equals(nationalID)) {
                return patient[i];
            }
        }
        return null;
    }
    
    public void registerPatient(String nationalID, String name, String phone) {
        if (nationalID.length() != 9 || name.length() == 0 || phone.length() == 0) {
            System.out.println("Invalid data. National ID must be 9 characters.");
        } else if (findByID(nationalID) != null) {
            System.out.println("Patient already registered: "+ findByID(nationalID).getName());
        } else if (count == patient.length) {
            System.out.println("The patient list is full.");
        } else {
            patient[count] = new Patient(nationalID, name, phone);
            count++;
            System.out.println("Patient registered successfully.");
        }
    }
}


package softwareengneeringproject;

import java.util.Scanner;


public class DispenseController {
    private Prescription prescription = new Prescription("123456789", "Paracetamol 500mg");
    
    
    public void dispense(String nationalID, Scanner input) {
        if (!prescription.getId().equals(nationalID)) {
            System.out.println("No prescriptions found.");
        } else if (prescription.isDispensed()) {
            System.out.println("Warning: already dispensed on "+ prescription.getDispensDate());
        } else {
            System.out.println("Medicine: " + prescription.getMedicine());
            System.out.print("Dispensing date: ");
            prescription.markDispensed(input.nextLine());
            System.out.println("Medication dispensed successfully.");
        }
    }
    
    
}


package softwareengneeringproject;

import java.util.Scanner;


public class SoftwareEngneeringProject {

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        AuthController auth = new AuthController();
        PatientController patients = new PatientController();
        DispenseController pharmacy = new DispenseController();
        
        while (true) {
            System.out.println("\n=== Patient Record and Treatment System ===");
            System.out.print("Username (or exit): ");
            String username = input.nextLine();
            if (username.equals("exit")) {
                break;
            }
            System.out.print("Password: ");
            String password = input.nextLine();

            UserAccount user = auth.login(username, password);
            if (user == null) {
                continue;
            }
            System.out.println("Welcome! Role: " + user.getRole());

            if (user.getRole().equals("Receptionist")) {
                System.out.print("National ID: ");
                String id = input.nextLine();
                System.out.print("Name: ");
                String name = input.nextLine();
                System.out.print("Phone: ");
                String phone = input.nextLine();
                patients.registerPatient(id, name, phone);
            } else {
                System.out.print("Patient national ID: ");
                pharmacy.dispense(input.nextLine(), input);
            }
        }
        
    }
    
}

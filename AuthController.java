
package softwareengneeringproject;


public class AuthController {
    private UserAccount[] user = new UserAccount[3];

    public AuthController() {
        user[0] = new UserAccount("reception", "1234", "Receptionist", true);
        user[1] = new UserAccount("pharma", "1234", "Pharmacist", true);
        user[2] = new UserAccount("old", "1234", "Receptionist", false);
    }
    
    public UserAccount login(String username, String password) {
        for (int i = 0; i < user.length; i++) {
            if (user[i].getUsername().equals(username)
                    && user[i].getPassword().equals(password)) {
                if (!user[i].isActive()) {
                    System.out.println("Account is deactivated.");
                    return null;
                }
                return user[i];
            }
        }
        System.out.println("Wrong username or password.");
        return null;
    }
    
    
}
    
    


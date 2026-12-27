
package softwareengneeringproject;


public class UserAccount {
    private String username ;
    private String password ;
    private String role ; 
    private boolean active ; 

    public UserAccount() {
    }

    public UserAccount(String username, String password, String role, boolean active) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.active = active;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public boolean isActive() {
        return active;
    }
    
    
}

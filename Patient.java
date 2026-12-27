
package softwareengneeringproject;


public class Patient {
    private String Id ; 
    private String name ;
    private String phone ;

    public Patient() {
    }

    public Patient(String Id, String name, String phone) {
        this.Id = Id;
        this.name = name;
        this.phone = phone;
    }

    public String getId() {
        return Id;
    }

    public String getName() {
        return name;
    }
    
    
    
    
}

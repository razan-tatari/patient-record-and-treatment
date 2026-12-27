
package softwareengneeringproject;


public class Prescription {
    private String Id ; 
    private String medicine ; 
    private boolean dispensed ; 
    private String DispensDate ; 

    public Prescription() {
    }

    public Prescription(String Id, String medicine) {
        this.Id = Id;
        this.medicine = medicine;
        this.dispensed = false ;
    }

    public String getId() {
        return Id;
    }

    public String getMedicine() {
        return medicine;
    }

    public boolean isDispensed() {
        return dispensed;
    }

    public String getDispensDate() {
        return DispensDate;
    }
    
    public void markDispensed(String date ){
        dispensed = true ; 
        DispensDate = date ; 
    }
    
    
}

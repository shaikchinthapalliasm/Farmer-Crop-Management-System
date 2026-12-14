public class Farmer {
    private String name;
    private String id;
    private String contactNumber;
    private String farmLocation;

    // Constructor
    public Farmer(String name, String id, String contactNumber, String farmLocation) {
        this.name = name;
        this.id = id;
        this.contactNumber = contactNumber;
        this.farmLocation = farmLocation;
    }

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getFarmLocation() {
        return farmLocation;
    }

    public void setFarmLocation(String farmLocation) {
        this.farmLocation = farmLocation;
    }

    // Display Farmer details
    public void displayFarmerInfo() {
        System.out.println("Farmer ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Contact Number: " + contactNumber);
        System.out.println("Farm Location: " + farmLocation);
        System.out.println("-----------------------------------");
    }
}
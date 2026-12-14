public class Crop {

    private String cropName;
    private String cropType;
    private String sowingDate;
    private String expectedHarvestDate;

    // Constructor (4 parameters – matches Main.java)
    public Crop(String cropName, String cropType,
                String sowingDate, String expectedHarvestDate) {
        this.cropName = cropName;
        this.cropType = cropType;
        this.sowingDate = sowingDate;
        this.expectedHarvestDate = expectedHarvestDate;
    }

    // Getters
    public String getCropName() {
        return cropName;
    }

    public String getCropType() {
        return cropType;
    }

    public String getSowingDate() {
        return sowingDate;
    }

    public String getExpectedHarvestDate() {
        return expectedHarvestDate;
    }

    // Display crop details
    public void displayCropInfo() {
        System.out.println("Crop Name            : " + cropName);
        System.out.println("Crop Type            : " + cropType);
        System.out.println("Sowing Date          : " + sowingDate);
        System.out.println("Expected Harvest Date: " + expectedHarvestDate);
        System.out.println("-----------------------------------");
    }
}
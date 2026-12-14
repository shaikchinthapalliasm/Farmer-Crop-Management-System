public class Expense {
    private String farmerId;
    private double seedCost;
    private double fertilizerCost;
    private double labourCost;
    private double irrigationCost;

    // Constructor
    public Expense(String farmerId, double seedCost, double fertilizerCost, double labourCost, double irrigationCost) {
        this.farmerId = farmerId;
        this.seedCost = seedCost;
        this.fertilizerCost = fertilizerCost;
        this.labourCost = labourCost;
        this.irrigationCost = irrigationCost;
    }

    // Getter & Setter
    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public double getSeedCost() {
        return seedCost;
    }

    public void setSeedCost(double seedCost) {
        this.seedCost = seedCost;
    }

    public double getFertilizerCost() {
        return fertilizerCost;
    }

    public void setFertilizerCost(double fertilizerCost) {
        this.fertilizerCost = fertilizerCost;
    }

    public double getLabourCost() {
        return labourCost;
    }

    public void setLabourCost(double labourCost) {
        this.labourCost = labourCost;
    }

    public double getIrrigationCost() {
        return irrigationCost;
    }

    public void setIrrigationCost(double irrigationCost) {
        this.irrigationCost = irrigationCost;
    }

    // Display Expense info
    public void displayExpenseInfo() {
        System.out.println("Farmer ID: " + farmerId);
        System.out.println("Seed Cost: " + seedCost);
        System.out.println("Fertilizer Cost: " + fertilizerCost);
        System.out.println("Labour Cost: " + labourCost);
        System.out.println("Irrigation Cost: " + irrigationCost);
        System.out.println("-----------------------------------");
    }

    // Total Expense
    public double getTotalExpense() {
        return seedCost + fertilizerCost + labourCost + irrigationCost;
    }
}
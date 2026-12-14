import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Farmer> farmers = new ArrayList<>();
        ArrayList<Crop> crops = new ArrayList<>();
        ArrayList<Expense> expenses = new ArrayList<>();

        int choice;

        do {
            System.out.println("==================================");
            System.out.println("   Farmer Crop Management System  ");
            System.out.println("==================================");
            System.out.println("1. Farmer Management");
            System.out.println("2. Crop Management");
            System.out.println("3. Expense Management");
            System.out.println("4. Profit Calculation");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // ---------- Farmer Module ----------
                case 1:
                    int farmerChoice;
                    do {
                        System.out.println("----- Farmer Management -----");
                        System.out.println("1. Add Farmer");
                        System.out.println("2. View Farmers");
                        System.out.println("0. Back");
                        System.out.print("Enter choice: ");
                        farmerChoice = sc.nextInt();
                        sc.nextLine();

                        switch (farmerChoice) {
                            case 1:
                                System.out.print("Enter Farmer ID: ");
                                String id = sc.nextLine();
                                System.out.print("Enter Name: ");
                                String name = sc.nextLine();
                                System.out.print("Enter Contact: ");
                                String contact = sc.nextLine();
                                System.out.print("Enter Location: ");
                                String location = sc.nextLine();

                                Farmer f = new Farmer(name, id, contact, location);
                                farmers.add(f);
                                System.out.println("Farmer added successfully!\n");
                                break;

                            case 2:
                                if (farmers.isEmpty()) {
                                    System.out.println("No farmers found!");
                                } else {
                                    for (Farmer farmer : farmers) {
                                        farmer.displayFarmerInfo();
                                    }
                                }
                                break;
                        }
                    } while (farmerChoice != 0);
                    break;

                // ---------- Crop Module ----------
                case 2:
                    int cropChoice;
                    do {
                        System.out.println("----- Crop Management -----");
                        System.out.println("1. Add Crop");
                        System.out.println("2. View Crops");
                        System.out.println("0. Back");
                        System.out.print("Enter choice: ");
                        cropChoice = sc.nextInt();
                        sc.nextLine();

                        switch (cropChoice) {
                            case 1:
                                System.out.print("Enter Crop Name: ");
                                String cropName = sc.nextLine();
                                System.out.print("Enter Crop Type: ");
                                String cropType = sc.nextLine();
                                System.out.print("Enter Sowing Date: ");
                                String sowingDate = sc.nextLine();
                                System.out.print("Enter Harvest Date: ");
                                String harvestDate = sc.nextLine();

                                // ✅ FIXED LINE (4 arguments only)
                                Crop c = new Crop(cropName, cropType, sowingDate, harvestDate);
                                crops.add(c);
                                System.out.println("Crop added successfully!\n");
                                break;

                            case 2:
                                if (crops.isEmpty()) {
                                    System.out.println("No crops found!");
                                } else {
                                    for (Crop crop : crops) {
                                        crop.displayCropInfo();
                                    }
                                }
                                break;
                        }
                    } while (cropChoice != 0);
                    break;

                // ---------- Expense Module ----------
                case 3:
                    int expenseChoice;
                    do {
                        System.out.println("----- Expense Management -----");
                        System.out.println("1. Add Expense");
                        System.out.println("2. View Expenses");
                        System.out.println("0. Back");
                        System.out.print("Enter choice: ");
                        expenseChoice = sc.nextInt();
                        sc.nextLine();

                        switch (expenseChoice) {
                            case 1:
                                System.out.print("Enter Farmer ID: ");
                                String fId = sc.nextLine();
                                System.out.print("Seed Cost: ");
                                double seed = sc.nextDouble();
                                System.out.print("Fertilizer Cost: ");
                                double fert = sc.nextDouble();
                                System.out.print("Labour Cost: ");
                                double labour = sc.nextDouble();
                                System.out.print("Irrigation Cost: ");
                                double irrig = sc.nextDouble();
                                sc.nextLine();

                                Expense e = new Expense(fId, seed, fert, labour, irrig);
                                expenses.add(e);
                                System.out.println("Expense added successfully!\n");
                                break;

                            case 2:
                                if (expenses.isEmpty()) {
                                    System.out.println("No expenses found!");
                                } else {
                                    for (Expense ex : expenses) {
                                        ex.displayExpenseInfo();
                                    }
                                }
                                break;
                        }
                    } while (expenseChoice != 0);
                    break;

                // ---------- Profit Module ----------
                case 4:
                    System.out.print("Enter Farmer ID: ");
                    String pfId = sc.nextLine();

                    double totalExpense = 0;
                    for (Expense ex : expenses) {
                        if (ex.getFarmerId().equals(pfId)) {
                            totalExpense += ex.getTotalExpense();
                        }
                    }

                    if (totalExpense == 0) {
                        System.out.println("No expenses found for this farmer!");
                        break;
                    }

                    System.out.print("Enter Selling Price: ");
                    double selling = sc.nextDouble();
                    sc.nextLine();

                    double profit = selling - totalExpense;
                    if (profit >= 0) {
                        System.out.println("Profit: " + profit);
                    } else {
                        System.out.println("Loss: " + (-profit));
                    }
                    break;

                case 0:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
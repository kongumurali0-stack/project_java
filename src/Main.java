import java.util.Scanner;

// Abstract Class (Abstraction)
abstract class Bill {

    public abstract double calculateBill();

    public void displayTitle() {
        System.out.println("\n========== WATER BILL ==========");
    }
}

// Child Class (Inheritance)
class WaterBill extends Bill {

    // Encapsulation
    private int customerId;
    private String customerName;
    private double units;

    // Constructor
    public WaterBill(int customerId, String customerName, double units) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.units = units;
    }

    // Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getUnits() {
        return units;
    }

    // Setters
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setUnits(double units) {
        this.units = units;
    }

    // Polymorphism (Method Overriding)
    @Override
    public double calculateBill() {

        double billAmount;

        if (units <= 30) {
            billAmount = units * 5;
        } else if (units <= 60) {
            billAmount = (30 * 5) + ((units - 30) * 8);
        } else {
            billAmount = (30 * 5) + (30 * 8) + ((units - 60) * 10);
        }

        return billAmount;
    }

    // Display Method
    public void displayBill() {

        displayTitle();

        System.out.println("Customer ID      : " + getCustomerId());
        System.out.println("Customer Name    : " + getCustomerName());
        System.out.println("Units Consumed   : " + getUnits());
        System.out.println("Total Water Bill : ₹" + calculateBill());
    }
}

// Main Class
class WaterBillManagementSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== WATER BILL MANAGEMENT SYSTEM =====");

        System.out.print("Enter Customer ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Water Units Consumed: ");
        double units = scanner.nextDouble();

        // Object Creation
        WaterBill bill = new WaterBill(id, name, units);

        // Method Call
        bill.displayBill();

        scanner.close();
    }
}
import java.util.Scanner;

interface ElectricityBill {
    double calculateBill(int units);
}

class Domestic implements ElectricityBill {
    public double calculateBill(int units) {
        return units * 5.0;
    }
}

class Commercial implements ElectricityBill {
    public double calculateBill(int units) {
        return units * 8.0;
    }
}

public class ElectricityBillGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("1. Domestic");
            System.out.println("2. Commercial");
            System.out.print("Enter customer type: ");
            int type = sc.nextInt();

            System.out.print("Enter units consumed: ");
            int units = sc.nextInt();

            if (units < 0) {
                throw new IllegalArgumentException("Units cannot be negative!");
            }

            ElectricityBill bill;

            if (type == 1) {
                bill = new Domestic();
            } else if (type == 2) {
                bill = new Commercial();
            } else {
                throw new IllegalArgumentException("Invalid customer type!");
            }

            System.out.println("Electricity Bill = Rs. "
                    + bill.calculateBill(units));

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter valid numbers.");
        }

        sc.close();
    }
}

import java.util.Scanner;

public class ElectricityBillCategory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter units: ");
        int units = sc.nextInt();

        if (units < 0) {
            System.out.println("Invalid Units");
        } else if (units <= 100) {
            System.out.println("Low Consumption");
        } else if (units <= 300) {
            System.out.println("Medium Consumption");
        } else if (units <= 500) {
            System.out.println("High Consumption");
        } else {
            System.out.println("Very High Consumption");
        }

        sc.close();
    }
}
import java.util.Scanner;

public class AtmWithdrawalEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int correctPin = 897577;
        double balance = 50000.0;

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == correctPin) {
            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();

            if (amount <= 0) {
                System.out.println("Invalid amount. Enter a positive amount.");
            } else if (amount > balance) {
                System.out.println("Insufficient balance.");
            } else {
                balance -= amount;
                System.out.println("Withdrawal successful. Remaining balance: " + balance);
            }
        } else {
            System.out.println("Incorrect PIN.");
        }

        sc.close();
    }
}
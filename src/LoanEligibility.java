import java.util.Scanner;

public class LoanEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter monthly salary: ");
        double salary = sc.nextDouble();

        if (age >= 21) {
            if (salary >= 25000) {
                System.out.println("Loan Eligible");
            } else {
                System.out.println("Salary is insufficient");
            }
        } else {
            System.out.println("Age criteria not satisfied");
        }

        sc.close();
    }
}
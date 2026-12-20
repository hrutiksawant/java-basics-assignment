import java.util.Scanner;

public class GreaterNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();

        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println("A is greater than B");
        } else if (b > a) {
            System.out.println("B is greater than A");
        } else {
            System.out.println("Both are equal");
        }

        sc.close();
    }
}
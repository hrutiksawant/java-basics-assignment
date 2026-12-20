import java.util.Scanner;
public class Result {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Marks: ");
        int mark = sc.nextInt();
        if (mark >= 40) {
            System.out.println("Congratulations! You Passed");
        } else {
            System.out.println("Sorry, You Faild");
        }
        sc.close();
    }
}

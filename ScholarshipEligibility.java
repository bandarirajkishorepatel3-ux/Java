import java.util.Scanner;

public class ScholarshipEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks");
        int marks = sc.nextInt();
        System.out.println("Enter your family income");
        int income = sc.nextInt();
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid input");

        } else if (income < 0) {
            System.out.println("Invalid input");
        } else if (marks >= 85 && income <= 300000 || marks >= 95) {
            System.out.println("Eligible");
        } else {
            System.out.println("Not eligible");
        }
        sc.close();
    }
}

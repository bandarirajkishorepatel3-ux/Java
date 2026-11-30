import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks");
        int marks = sc.nextInt();
        if (marks > 100) {

            System.out.println("invalid input");
        } else if (marks < 0) {
            System.out.println("invalid input");

        } else if (marks < 100) {
            System.out.println("Grade A");

        } else if (marks > 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else if (marks >= 60) {
            System.out.println("Grade C");
        } else if (marks >= 40) {
            System.out.println("Grade D");
        } else {
            System.out.println("fail");
        }
        sc.close();
    }

}

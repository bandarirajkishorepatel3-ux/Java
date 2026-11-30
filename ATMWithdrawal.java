import java.util.Scanner;

public class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Account Balance : ");
        int balance = sc.nextInt();
        System.out.println("Enter Amount = ");
        int amount = sc.nextInt();
        if (amount <= 0) {
            System.out.println("Invalid Amount : ");
        } else if (amount > balance) {
            System.out.println("Insufficent Balance : ");
        } else if (amount % 100 == 0) {
            System.out.println("Remaning Balance" + (balance - amount));
        } else {
            System.out.println("Invalid denomination");
        }
        sc.close();
    }
}

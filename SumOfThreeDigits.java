import java.util.Scanner;

public class SumOfThreeDigits {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("enter three digit number:");
int number = sc.nextInt();
int hundreds = number / 100;
int tens = (number / 10) %10;
int ones = number % 10;
int total = hundreds+tens+ones;
System.out.println("value at hundreds = " + hundreds);
System.out.println("value at tens = " + tens);
System.out.println("value at ones = " + ones);
System.out.println("Sum Of the Digits = " + (total));
sc.close();
}
}
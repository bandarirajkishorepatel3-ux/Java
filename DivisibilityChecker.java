import java.util.Scanner;
public class DivisibilityChecker {
    public static void main(String[] args){
        Scanner sc = new  Scanner(System.in);
        System.out.println("Enter an integer = ");
        int num = sc.nextInt();
        if (num % 3 == 0 && num % 5== 0)  {
            System.out.println("Divisible");
        }else{
            System.out.println("Not divisible");
        }
        sc.close();
    }
}

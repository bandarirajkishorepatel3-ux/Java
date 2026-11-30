import java.util.Scanner;

public class main2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num:");
 int num =sc.nextInt();
 System.out.println("Enter num2:");
 int num2 = sc.nextInt();
 System.out.println("addition =" +(num+num2));
 System.out.println("sub = " +(num - num2));
 System.out.println("mul =" +(num*num2));
 System.out.println("division = " +(num/num2));
 System.out.println("reminder =" +(num%num2));
 System.out.println("decimal division" +((double)num/num2));
 sc.close();

    }
    
}

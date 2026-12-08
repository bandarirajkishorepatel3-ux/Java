import java.util.Scanner;
public class LoginValidator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int id= 1234;
        int pass = 5678;
        System.out.println("Enter User Id : ");
        int  UserId = sc.nextInt();
        System.out.println("Enter your pin");
        int Pin = sc.nextInt();
        if (id == UserId && pass == Pin) {
            System.out.println("Access granted ");
        }else{
            System.out.println("Access denied");
        }
        sc.close();
    }
    
}
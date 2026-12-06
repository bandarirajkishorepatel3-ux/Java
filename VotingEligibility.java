import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args){
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enter your age : ");
        int age = Sc.nextInt();
        if (age >= 18) {
            System.out.println("Eligible to Vote");
            
        }else {
            System.out.println("Not eligible to vote");

        }
        Sc.close();

        
    }
    
}

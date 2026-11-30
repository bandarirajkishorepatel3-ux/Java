import java.util.Scanner;;
public class main3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter maths score =");
        int Maths = sc.nextInt();
        System.out.println("enter physics score =");
        int physics = sc.nextInt();
        System.out.println("enter social score = ");
        int social = sc.nextInt();
        int Total = Maths+physics+social;
        System.out.println("Total score = " + (Total));
        System.out.println("Average score = " + ((double)(Total)/3));
        System.out.println("percentage =%" + ((double)(Total)/3));
        sc.close();
        
    }
    
}

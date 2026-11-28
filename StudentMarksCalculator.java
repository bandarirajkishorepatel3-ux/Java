import java.util.Scanner;;
public class StudentMarksCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter maths score =");
        int Maths = sc.nextInt();
        System.out.println("enter physics score =");
        int physics = sc.nextInt();
        System.out.println("enter social score = ");
        int social = sc.nextInt();
        System.out.println("Total score = " + (Maths+physics+social));
        System.out.println("Average score = " + ((Maths+physics+social)/3));
        System.out.println("percentage =" + ((Maths+physics+social)/3));
        sc.close();
        
    }
    
}

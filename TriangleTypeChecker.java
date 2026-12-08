import java.util.Scanner;
public class TriangleTypeChecker {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter lengths of the sides of the triangle ");
        System.out.println("Enter side1 = ");
        int side1 = sc.nextInt();
         System.out.println("Enter side2 = ");
int side2 = sc.nextInt();
System.out.println("Enter side3 =  ");
int side3 = sc.nextInt();
if (side1 <= 0||side2 <= 0||side3 <= 0) {
    System.out.println("Invalid input");
}else{
    if ((side1 + side2 > side3)&&(side2 + side3 > side1)&&(side1+side3 >side2)) {
        System.out.println("Triangle is valid");

    }else{
        System.out.println("Invalid traingle");
    }if ((side1 == side2)&&(side2 == side3)&&(side3 == side1)) {
        System.out.println("Equliteral triangle = ");
        
    }else{
        if ((side1 != side2)&&(side2 != side3)&&(side3 != side1)) {
            System.out.println("Scalene traiangle");
            
        }else if( (side1 == side2 )||(side2 == side3)||(side3 == side1) ){
System.out.println("Isosceles triangle");            
        }
        
        
    }
}

sc.close();
    }
}

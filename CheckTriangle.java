import java.util.Scanner;
public class CheckTriangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the sides of the triangle: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if(a+b>c || a+c>b || b+c>a){
            System.out.println("The triangle exists.");
             if(a==b && b==c){
            System.out.println("It is an equilateral triangle.");
        }
        else if(a==b || b==c){
            System.out.println("Isoscales triangle.");
        }
        else{
            System.out.println("Scalene triangle.");
        }
        }
        else{
            System.out.println("The triangle does not exist.");
        }
       
    } 
}

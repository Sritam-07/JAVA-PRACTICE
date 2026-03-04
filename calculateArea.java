import java.util.*;
public class calculateArea {
    public static void main(String[] args){
        calculateArea c = new calculateArea();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of the circle:");
        double r = sc.nextDouble();
        System.out.println("Area of the circle is "+c.calculate(r));
        
        System.out.print("Enter the length and breadth of the rectangle:");
        double l = sc.nextDouble();
        double b = sc.nextDouble();
       System.out.println("Area of the rectangle is "+c.calculate(l,b));

        System.out.print("Enter the side of square:");
        float s = sc.nextFloat();
        System.out.println("Area of the Square is "+c.calculate(s));
        sc.close();
    
    }


    public double calculate(double r){
        return 3.14*r*r;
    }

     public double calculate(double l , double b){
        return l*b;
    }

    public double calculate(float s){
        return s*s;
    }


    
}

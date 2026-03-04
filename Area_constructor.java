import java.util.Scanner;
public class Area_constructor {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
   Triangle t = new Triangle();
   t.area();
   Square s = new Square(); 
    s.area();
    Rectangle r = new Rectangle();
    r.area();

    }
    
}

class Triangle{
    void area(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the base and height of the triangle:");
        double base = sc.nextDouble();
        double height = sc.nextDouble();
        System.out.println("Area of Triangle: " + (0.5 * base * height));
    }
}

class Square{
    void area(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of the Square:");
         // Using int for side to keep it simple, but could be double for more precision
        int side = sc.nextInt();
        System.out.println("Area of Square: " + (side*side));
    }
}

    class Rectangle{
    void area(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length and breadth of the Rectangle:");
        int length = sc.nextInt();
        int breadth = sc.nextInt();
        System.out.println("Area of Rectangle: " + (length * breadth));
    }
    }
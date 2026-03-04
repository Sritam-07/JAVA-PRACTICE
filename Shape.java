/*public class Constructor {
    public Constructor(){
        int a = 2;
        int b= 3;
        int c = a + b;
        System.out.println("Sum is : "+c);
    }
    
}


class Constructor2 {
    public Constructor2(){
        int a = 5;
        int b = 3;
        int c = a - b;
        System.out.println("Sub is : "+c);
    }
}

class Main{
    public static void main(String[] args){
        Constructor ob = new Constructor();
        Constructor2 ob2 = new Constructor2();

    }
}*/

import java.util.*;
public class Shape{
  public static void main(String[] args){
  
    Circle c = new Circle();
    Square s = new Square();

  }
}


class Circle extends Shape {
    public Circle(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of the circle: ");
        int radius = sc.nextInt();
        int Area = (int)(Math.PI * radius * radius);
        System.out.println("Area of Circle is: " + Area);

    }
}

class Square extends Shape {
    public Square(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of the square: ");
        int side = sc.nextInt();
        int Area = side * side;
        System.out.println("Area of Square is: " + Area);
    }
}
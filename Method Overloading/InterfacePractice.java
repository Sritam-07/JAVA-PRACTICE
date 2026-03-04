// import java.util.*;
// interface demo{
//     int sum(int a , int b);
// } 

// class demo2 implements demo{
//     public int sum(int a , int b){
//         return (a+b);
//     }
// }

// class demo3 {
//     void print(int result){
//         System.out.println("The sum is :" +result);
//     }
// }


// class InterfacePractice{
//     public static void main(String args[]){
//         demo2 d = new demo2();
//         int result = d.sum(5, 10);
//         demo3 p = new demo3();
//         p.print(result);
//     }

// }


// import java.util.*;
// interface shape{
//     void calculateArea();
//     void calculatePerimeter();
// }

// class Circle implements shape{
//     double radius;
//     Circle(double radius){
//         this.radius = radius;
//     }
//         public void calculateArea(){
//         System.out.println("The area of Circle is:"+(3.14*radius*radius));
//     }
//     public void calculatePerimeter(){
//         System.out.println("The Perimetr is:"+(2*3.14*radius));
//     }

// } 

// class Rectangle implements shape{
//     double length , breadth;
//     Rectangle(double length, double breadth){
//         this.length = length;
//         this.breadth = breadth;
//     }
//         public void calculateArea(){
//         System.out.println("The area of Rectangle is:"+(length*breadth));
//     }
//     public void calculatePerimeter(){
//         System.out.println("The Perimetr of rectangle is:"+(2*(length+breadth)));
//     }

// } 


// class Triangle implements shape{
//     double base, height;
//     Triangle(double base , double height){
//         this.base = base;
//         this.height = height;
//      }
//         public void calculateArea(){
//         System.out.println("The area of Triangle is:"+(0.5*base*height));
//     }
//     public void calculatePerimeter(){
//         Scanner sc = new Scanner(System.in);
//         double s1 = sc.nextDouble();
//         double s2 = sc.nextDouble();
//         double s3 = sc.nextDouble();
//         System.out.println("The Perimetr of Triangle is:"+(s1+s2+s3));
//     }

// }

// class InterfacePractice{

//     public static void  main(String[] args){
//         Circle c = new Circle(5.0);
//     c.calculateArea();
//     c.calculatePerimeter();

//     Rectangle r = new Rectangle(4.0,10.0);
//     r.calculateArea();
//     r.calculatePerimeter();

//     Triangle t = new Triangle(4.0,5.0);
//     t.calculateArea();
//     t.calculatePerimeter();
//     }
    

// }

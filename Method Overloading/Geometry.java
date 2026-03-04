import java.util.Scanner;
public class Geometry {
    public double area(double r){
        return 3.14*r*r;
    }
    public double area(double base,double height){
        return (1.0/2.0)*base*height;
    }
    public int area(int length , int breadth){
        return length*breadth;
    }
    public static void main(String[] args){
        Geometry ob = new Geometry();
        System.out.println (ob.area(5.0));
        System.out.println (ob.area(5,10));
        System.out.println (ob.area(4.0,5.0));
    }
}

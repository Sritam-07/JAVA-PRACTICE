import java.util.Scanner;
public class KmToMiles {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
System.out.println("Enter the distance in km:");
float a = sc.nextFloat();
float mile = 0.621f * a ;
System.out.println("The distance in  miles is:" +mile);
    }
    
}

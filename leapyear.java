import java.util.Scanner;
public class leapyear {
    public static void main (String[] args){
        System.out.println("Enter a year to check for leap year:");
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
       
            if(a % 4 == 0 && a%100!=0 || a%400 == 0){
                System.out.println("It is a Leap Year");
            }
        }
    }

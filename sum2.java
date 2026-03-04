import java.util.Scanner;
public class sum2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a, b, sum=0;
        System.out.println("Enter the value of first number:");
         a = sc.nextInt();
        System.out.println("Enter the value of second number:");
         b = sc.nextInt();
        sum = a + b;
        System.out.println("sum is" +sum);
       
    }
    
}

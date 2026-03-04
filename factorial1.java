import java.util.Scanner;

public class factorial1{
    public static void main(String args[]) {
        System.out.println("Enter an number to find the factorial of the number..");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = 0;
        try{
             int result = factorial(n);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            
        }
       
        System.out.println("The factorial of the given num is :" + result);
    }

    static int factorial(int num) {
        try {
            if (num < 0) {
                throw new IllegalArgumentException("Number cannot be negative");

            } else {
                int fact = 1;
                for (int i = num; i >= 1; i--) {
                    fact *= i;
                }
                return fact;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return -1;
        }
    }
}

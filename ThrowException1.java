import java.util.*;

public class ThrowException1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age;
        
        while (true) {
            System.out.print("Enter your age: ");
            age = sc.nextInt();
            
            try {
                if (age < 18) {
                    throw new ArithmeticException("Invalid age - You must be 18 or older.");
                }
                break; // Exit loop if age is valid
            } catch (ArithmeticException e) {
                System.err.println(e.getMessage()); // Print error message
                System.err.println("Please try again.");
            }
        }
        
        System.out.println("Valid age. Welcome!");
        sc.close();
    }
}
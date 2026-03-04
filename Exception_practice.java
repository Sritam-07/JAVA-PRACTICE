import java.util.*;
public class Exception_practice {
    public static void main(String[] args) extends Exception{

   /*  public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter an integer: ");
        int a = Integer.parseInt(br.readLine());
        int b = Integer.parseInt(br.readLine());
        try {
            Divide(a, b);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input. Please enter valid integers.");
        } catch (IOException e) {
            System.out.println("Error: An I/O error occurred.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
        finally {
            System.out.println("Execution completed.");
        }
        
    }
public static void Divide(int a,int b){
        int c = a/b;
        System.out.println("Result of division: " + c);
      
}*/
/*Scanner sc = new Scanner(System.in);
try {
    int a = 10;
    int b = sc.nextInt();
    if (b < 0) {
        throw new IllegalArgumentException("Negative numbers not allowed");
    }
    int result = a/b;
} 
catch(ArithmeticException e) {
    System.out.println("HaHa");
} 
catch(IllegalArgumentException e) {
    System.out.println("HeHe");
}*/

int [] arr = {1, 2, 3, 4, 5};
int i = 0;
while(true && i < 5){
    try{
    System.out.println("Enter an index number to Access the numbers :");
    int index = new Scanner(System.in).nextInt();
    System.out.println("The number at index " + index + " is: " + arr[index]);
    break;
}
catch(ArrayIndexOutOfBoundsException e) {
    System.out.println("Index out of bounds. Please enter a valid index between 0 and " + (arr.length - 1) + ".");
     i++;
}
catch(InputMismatchException e) {
    System.out.println("Invalid input. Please enter a valid integer index.");
    i++;
}

if(i == 5) {
    try{
        throw new MyException("You have exceeded the maximum number of attempts.");
    } catch (MyException e) {
        System.out.println(e.getMessage());
    }
}
}
}
}

class MyException extends Exception {
    public MyException(String message) {
        super(message);
    }
}
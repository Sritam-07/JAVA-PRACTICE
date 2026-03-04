import java.util.*;
class Practice extends Exception {
    public static void main(String[] args) throws MyException{
        Scanner sc = new Scanner(System.in);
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
                try {
                    throw new MyException("You have exceeded the maximum number of attempts.");
                } catch(MyException e) {
                    System.out.println(e.getMessage());
                    System.exit(1); // Optional: Exit program after max attempts
                }
}
}
}
}

class MyException extends Exception {
    public MyException(String message){
        super(message);
    }
}
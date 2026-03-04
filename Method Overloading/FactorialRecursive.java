import java.util.Scanner;
public class FactorialRecursive {
    public int fact(int n){
        if(n==0){
            return 1;
        }
        else{
            return n*fact(n-1);
        }
    }
    public static void main(String[] args){
        System.out.println("Enter the number you want to find the factorial ...");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        FactorialRecursive f = new FactorialRecursive();
        if(n<0){
            System.out.println("The factorial of -ve number can't be found");
        }
        else if(n<18){
             int factorial = f.fact(n);
              System.out.println("The factrial of "+ n +" is: "+factorial);
        }
        else{
            System.out.println("The factorial of the number cant be found..");
        }
       

    }
}

import java.util.*;
public class NestedTryCatch {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = 50 ;
        int c = 2;
        boolean f = false;  
        while(!f){
        int b = sc.nextInt();
        
    try{
    int result  = a/b;
    System.out.println(result);

           try{
          int result2 = a/c;
          System.out.println(result2);
          f=true;
           }

           catch(ArithmeticException e){
           System.out.println("Invalid Operation");
          }
         }
    catch(ArithmeticException e){
    System.out.println("Invalid Operation dividing by zero not possible.");

    }
    }
}
}
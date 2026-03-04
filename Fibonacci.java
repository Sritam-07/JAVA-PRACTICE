import java.util.Scanner;
public class Fibonacci {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range you want to find the fibonacci series:");
        int n = sc.nextInt();
        System.out.println("Enter the number you want to check :");
        int numtocheck = sc.nextInt();
        int firstterm =0;
        int secondterm =1;
        boolean found = false;
        System.out.print(firstterm+" "+secondterm);
        for(int i = 3 ;i<=n;i++){
            int thirdterm = firstterm + secondterm;
            System.out.print(" "+thirdterm);
            firstterm = secondterm;
            secondterm = thirdterm;
             if(numtocheck == firstterm || numtocheck== secondterm ){
                found =true;
             }
            if(numtocheck == thirdterm){
                 found =true;
            }
           
        }
         if(found){
            System.out.println("\nThe element found");
         }
         else{
             System.out.println("\nThe element not found");
         }
       

    } 
    
}

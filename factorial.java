import java.util.Scanner;
public class factorial {
    public static void main(String [] args){
        System.out.println("Enter an number to find its factorial:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        int result = fact;
        System.out.println("The required factorial is :"+result);
    }
    
}

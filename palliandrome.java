import java.util.Scanner;
public class palliandrome {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int rev=0,org,n,rem;
        System.out.println("Enter an number to check for palliandrome ");
        n = sc.nextInt();
        org=n;
        while(n!=0){
            rem = n%10;
            rev=rev*10+rem;
            n=n/10;
        }
        if(rev==org){
            System.out.println("Palliandrome");
        }
        else{
            System.out.println("Not a palliandrome number");
        }

    }
    
}

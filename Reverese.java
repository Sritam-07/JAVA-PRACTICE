import java.util.Scanner;
public class Reverese {
    public static void main ( String []args){
        Scanner sc = new Scanner (System.in);
        int originalnum , temp=0,revnum=0,n,rem;
        System.out.println("Enter the number you want to reverse :");
        n =sc.nextInt();
        while(n!=0){
            rem = n%10;
            revnum = revnum*10+rem;
            n=n/10;

        }
        System.out.println("Rev num is:"+revnum);


    }
}
import java.util.Scanner;
public class armstrong {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n,orgnum,k=0,sum=0;
        System.out.println("Enter an number to check for armstrong number:");
        n=sc.nextInt();
        orgnum=n;
        int temp=n;
        while(temp!=0){
            temp=temp/10;
            k++;
        }
        temp = n;
        while(temp!=0){
            int digit=temp%10;
            sum+=Math.pow(digit,k);
            temp=temp/10;
        }
        if(orgnum==sum){
            System.out.println("Armstrong number");
        }
        else{
            System.out.println("Not an Armstrong number");
        }
    }
    
}

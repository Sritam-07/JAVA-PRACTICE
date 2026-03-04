import java.util.Scanner;
public class strong {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int sum = 0 ,digit,n,orgnum;
        System.out.println("Enter an  number to check for strong number");
        n=sc.nextInt();
        orgnum=n;
        int temp=n;
        while(temp!=0){
            digit=temp%10;
            int fact=1;
            for(int i=1;i<=digit;i++){
                fact=fact*i;
            }
            sum+=fact;
            temp=temp/10;
            
        }
         if (sum == orgnum) {
            System.out.println(orgnum + " is a Strong Number.");
        } else {
            System.out.println(orgnum + " is NOT a Strong Number.");
        }
    }
}

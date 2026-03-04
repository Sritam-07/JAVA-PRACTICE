import java.util.Scanner;
public class perfect {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an number to check for the perfect number :");
        int n = sc.nextInt();
        int orgnum = n;
        int sum = 0;
        for(int i = 1;i<n;i++){
            if(n%i==0){
                sum+=i;
            }

        }
        if(sum == orgnum){
            System.out.println("Perfect number.");
        }
        else{
            System.out.println("Not a perfect number.");
        }

    } 
    
}

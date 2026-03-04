import java.util.*;
public class ReversefirstandlastString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k=0;
        String numstr = Integer.toString(n);
        
       char first = numstr.charAt(0);
       char last =numstr.charAt(numstr.length()-1);
        
        while(n!=0){
            n = n/10;
            k++;
        }
        if(k == 1 ){
            System.out.println("The entered number "+ n + " is a single digit number.");
        }
        else if(k == 2){
            System.out.println(" "+last +first);
        }
        else{
            String middle = numstr.substring(1,numstr.length()-1);
            String revStr = last + middle + first ;
            int revint = Integer.parseInt(revStr);
            System.out.println(revint);
        }


    }
}

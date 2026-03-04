import java.util.Scanner;
import java.util.Scanner;
public class RecursivePalindrome {
    public boolean checkReverse(int i , String n){
        int length = n.length();
        if(i>=length/2)
            return true;
        if(n.charAt(i) != n.charAt(length-i-1)){
            return false;
        }
        return checkReverse(i+1, n);
    }

    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name");
        String n = sc.nextLine();
        RecursivePalindrome p = new RecursivePalindrome();
        int i = 0;
        boolean result = p.checkReverse(i, n);
        if(result){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome String");
        }
    }
}

import java.util.Scanner;
public class Firstlastreverse{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rem = 0 , k=0 , numdiv =1,temp,firstdigit,lastdigit,middledigit;
        temp = n;
        while(temp!=0){
            temp=temp/10;
            k++;
        }
        for(int i =1 ; i < k ;i++){
            numdiv = numdiv *10;
        }
            firstdigit = n/numdiv;
            lastdigit = n%10;
            System.out.println(lastdigit);
            System.out.println(firstdigit);
            middledigit = (n % numdiv)/10;
            System.out.println(middledigit);
            int rev = (lastdigit * numdiv) + middledigit*10 + firstdigit ;
             System.out.println(rev);      
    }

}
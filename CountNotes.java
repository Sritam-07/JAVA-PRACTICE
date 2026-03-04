import java.util.Scanner;
public class CountNotes {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int note2000=0,note500=0,note200=0,note100=0,note50=0,note20=0,note10=0;
        int amount;
        System.out.println("Enter the amount to count the notes:");
        amount = sc.nextInt();
        if(amount >= 2000){
            note2000 = amount/2000;
            amount = amount % 2000;
        }
        if(amount >= 500){
            note500 = amount/500;
            amount = amount%500;
        }
        if(amount >= 200){
            note200 = amount/200;
            amount = amount%200;
        }
        if(amount >= 100){
            note100 = amount/100;
            amount = amount%100;
        }
        if(amount >= 50){
            note50 = amount/50;
            amount = amount%50;
        }
         if(amount >= 20){
            note20 = amount/20;
            amount = amount%20;
        }
        if (amount >= 10){
            note10 = amount/10;
            amount = amount%10;
        }
        System.out.println("Currency Notes Count:");
        System.out.println("2000: " + note2000);
        System.out.println("500: " + note500);
        System.out.println("200: " + note200);
        System.out.println("100: " + note100);
        System.out.println("50: " + note50);
        System.out.println("20: " + note20);
        System.out.println("10: " + note10);


    }
}

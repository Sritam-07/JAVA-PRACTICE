import java.util.Random;
import java.util.Scanner;
public class Stone_paper_scissor {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int user_choice,comp_choice;
        
        do{
            System.out.println("Please Enter your choice:");
            System.out.println("1.Stone");
            System.out.println("2.paper");
            System.out.println("3.Scissor");
            System.out.println("4.Exit");
            user_choice = sc.nextInt();
            comp_choice=rand.nextInt(3)+1;
             determine_winner(user_choice,comp_choice);
        }while(user_choice!=4);
       

    }
    static void determine_winner(int user,int comp){
        if(user==comp){
            System.out.println("DRAW");
        }
        
        else if (user == 1 && comp == 2 || user == 2 && comp == 1 || user == 3 && comp == 2){
            System.out.println("YOU WIN");
        }
        else{
            System.out.println("YOU LOSE!");
        }
    }
}

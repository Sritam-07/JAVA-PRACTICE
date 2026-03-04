import java.util.Scanner;
import java.util.Random;
public class ROCK_PAPER_SCISSOR {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        Random rand =new Random();
        int user_choice; 
        do{
             int computer_choice = rand.nextInt(3)+1;
        System.out.println("1.ROCK");
        System.out.println("2.PAPER");
        System.out.println("3.SCISSOR");
        System.out.println("4.EXIT");
        System.out.println("PLEASE ENTER YOUR CHOICE(1-3)");
        user_choice=sc.nextInt();
        check_winner(user_choice,computer_choice);
        }while(user_choice!=4);
    }
   static void check_winner(int user,int computer){
    if(user==computer){
        System.out.println("IT's A TIE");
    }
    else if
        ((user==1 && computer==3)||
          ( user==2 && computer==1)||
          (user==3 && computer==2)){
            System.out.println("YOU WIN");
          }
          else{
            System.out.println("COMPUTER WINS!");
          }
        }
    }

        


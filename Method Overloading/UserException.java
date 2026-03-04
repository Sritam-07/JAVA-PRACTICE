import java.util.Scanner;
public class UserException extends Exception{
    public UserException(String str){
        super(str);
    }
    static void checkAge(int age){
        try{
            if(age<18){
            throw new UserException("Ineligible to vote");
        }
        else{
            System.out.println("You can vote..");
        }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        
    }
    public static void main(String args[]){
        System.out.println("Enter the age to check for validation");
        Scanner sc =new Scanner(System.in);
        int age = sc.nextInt();
        checkAge(age);
    }
}

import java.util.Scanner;
public class StudentAgeValidator {

    public static void main(String[] args){
        System.out.println("Enter an age to check for vote");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        myException.validateAge(age);
    }
    
}

class myException extends RuntimeException{
    static void validateAge(int a){
        try{
            if(a<18){
                throw new myException();
            }
            else{
                System.out.println("You are eligible to vote...");
            }
        }catch(myException e){
            System.out.println("please enter an valid age..");
        }
    }

    myException(){
      System.out.println("invalid age");
    }
}


import java.util.*;
class MyException extends Exception{
    public MyException(String message){
        super(message);
    }
}

class MoneyCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount you want to store :");
        try{
            int money = sc.nextInt();
           if(money < 0){
            throw new MyException("Negative value not allowed");
           }
           System.out.println("Money deposited successfully...");
        }
         catch (MyException e){
            System.out.println(e.getMessage());
        }

        catch (InputMismatchException e ){
            System.out.println("Not a integer type... ");
        }
        finally{
            sc.close();
        }
        
    }
}
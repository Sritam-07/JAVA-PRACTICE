import java.util.*;
interface bankdeposit{
    double deposit(double amount);
    double getBalance();
}

class Main {
    public static void main(String[] args){
        bankdeposit d= new bankDeposits();
        System.out.println("Enter the money you want to deposit : ");
        Scanner sc = new Scanner (System.in);
        double amt = sc.nextDouble();
        d.deposit(amt);
         System.out.println("The total balance is : "+d.getBalance());

    }
        }
    
    
    
class bankDeposits implements bankdeposit{
    
 private double balance = 10000.00;
  public double deposit(double amt){
        if (amt >= 0) {
            balance += amt;
        } else {
            System.out.println("Invalid Amount");
        }
        return balance;
    }
    public double getBalance(){
        return balance;
    }
   
}
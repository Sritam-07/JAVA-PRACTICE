import java.util.Scanner;
public class bankaccount {
    int accno;
    double initialBalance = 10000;
    String name;
    double amount;
    bankaccount(int accno,double initialBalance,String name){
        this.accno = accno;
        this.initialBalance=initialBalance;
        this.name = name;
    }
    void deposit(){

    }

    void withdraw(double amt){
        if(initialBalance-amt<100 || initialBalance<=100 || amt>initialBalance){
            System.out.println("Invalid balance cannot withdraw..");
        }
        else{
            initialBalance-=amt;
            System.out.println("Successfully withdrawn amount"+amt);
            System.out.println("Remaining balance is "+initialBalance);
        }

    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
         System.out.println("Enter your account no:");
        int accno = sc.nextInt();
         final double initialBalance = 10000;
         System.out.println("Enter the amount you want to withdraw");
         double amt = sc.nextDouble();
        bankaccount b = new bankaccount(accno, initialBalance, name);
        Saving s = new Saving(accno,initialBalance,name);
        s.withdraw(amt);
    }
}

class Saving extends bankaccount{
    Saving(int accno , double initialBalance , String name){
        super(accno,initialBalance,name);
    }
     void withdraw(double amt){
        if(initialBalance-amt<100 || initialBalance<=100 || amt>initialBalance){
            System.out.println("Invalid balance cannot withdraw..");
        }
        else{
            initialBalance-=amt;
            System.out.println("Successfully withdrawn amount"+amt);
            System.out.println("Remaining balance is "+initialBalance);
            System.out.println("Name is "+name);
            System.out.println("Account number is "+accno);

        }

    }

}
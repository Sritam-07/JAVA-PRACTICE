import java.util.Scanner;
import java.io.IOException;
class myNewException extends Exception{
	 myNewException(String str) {
		 super(str);
	 }
 }
 class Payment{
	 static int balance = 300;
	public static void main(String args[]) {
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the amount to be paid :");
			int payAmt = sc.nextInt();
            if(payAmt>balance) {
			throw new myNewException("Insufficient balance");
		    }	
            else {
            	balance-=payAmt;
            	System.out.println("Withdrawn Successfully..");
            	System.out.println("Current balance = "+balance);
            }
			}catch(Exception e) {
				e.printStackTrace();
		}
	}
}
 


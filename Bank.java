import java.util.*;

class Deposits{
  private int money;
  public void setMoney(int money){
   this.money = money;

  }
public int getMoney(){
    return money;
}
}
public class Bank{
   public static void main(String[] args){
      Deposits d = new Deposits();
      d.setMoney(5000);
      System.out.println("Available balance : "+d.getMoney() );

   }    
}

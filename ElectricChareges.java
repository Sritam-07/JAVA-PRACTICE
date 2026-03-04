import java.util.Scanner;
public class ElectricChareges {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the units consumed : ");
        float unit = sc.nextFloat();
        float total_amt = 0.0f,charges = 0.0f, surcharge = 0.0f ;
        if(unit <= 50){
           charges= (unit) * 0.50f;
        }
        if(unit <=150){
            charges = 50 * 0.50f + (unit - 50) * 0.75f;
        }
        if(unit <=250){
            charges = 50 * 0.50f + (100) * 0.75f + (unit - 150) * 1.20f;
        }
        else {
            charges = 50 * 0.50f + (100) * 0.75f + (100) * 1.20f + (unit - 250) * 1.50f;
        }
        surcharge = charges * 0.2f;
        total_amt = charges + surcharge;
        System.out.println("Total charges is : "+total_amt);

    } 
}

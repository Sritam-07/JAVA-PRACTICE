import  java.util.*;
public class practiceset4{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year you want to check for leap year :");
        /*float income = sc.nextFloat();
        float tax = 0 ;
        if(income < 2.5 ){
            tax+= 0;
            System.out.println("TAX will be :" +tax);
        }
        else if(income >= 2.5 && tax < 5.0){
            tax = (2.5f*0.0f) + (income - 2.5f) * 0.05f;
            System.out.println("TAX will be :" +tax);
        }
        else if(income >= 5.0 && tax < 10.0){
            tax = (2.5f*0.0f) + (5.0f - 2.5f) * 0.05f + (income - 5.0f) * 0.2f;
            System.out.println("TAX will be :" +tax);
        }
        else {
              tax = (2.5f*0.0f) + (5.0f - 2.5f) * 0.05f + (10.0f - 5.0f) * 0.2f + (income - 10.0f)*0.3f;
            System.out.println("TAX will be :" +tax);

        }*/
        int year = sc.nextInt();
        if(year % 4 == 0 || year % 100!=0 && year % 400 == 0){
            System.out.println("leap year");
        }
        else {
             System.out.println("not leap year");
        }
}
}
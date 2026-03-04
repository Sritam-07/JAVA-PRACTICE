import java.util.Scanner;
public class NccEligibility {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your height in cm:");
        float height = sc.nextFloat();
        System.out.println("Enter your weight in kg:");
        float weight = sc.nextFloat();
        if(height >=160 &&  height <=200 && weight >= 60  && weight <=80){
            System.out.println("Congratulations! You are selected. ");
        }
        else{
            System.out.println("You are not selected.");
            if(height < 160 && weight <60 ){
                System.out.println("REASON: You are not selected for height and weight.");
            }
            else if( height<=160 ){
                System.out.println("REASON: You are not selected for height.");
            }
            else if(weight<=60 `){
                System.out.println("REASON: You are not selected due to height.");
            }

        }


    }
}

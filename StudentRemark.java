import java.util.Scanner;
public class StudentRemark {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        float marks;
        System.out.println("Enter your marks:");
        marks = sc.nextFloat();
        if(marks>=60.00){
            System.out.println("Excellent marks");
        }
        else{
            System.out.println("POOR MARKS ! NEEDS MORE PRACTICE");
        }

    }
}

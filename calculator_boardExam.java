import java.util.Scanner;
public class calculator_boardExam {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Full of each subject");
        int total = sc.nextInt();
        System.out.println("Enter the total subjects:");
        int sub=sc.nextInt();
        int i=0;
        int marks_Obtained=0;
        while(i<sub){
            System.out.println("Enter the marks of "+ (i+1) +" sub:");
            int marks=sc.nextInt();
            if(marks>=total){
                System.out.println("Full makrs of a subject cannot exceed its value");
                break;
            }
            marks_Obtained += marks;
            i++;
        }
        double percentage = (double)(marks_Obtained)/((double)(sub)*(double)(total))*100;
        System.out.println("The required percentage is :"+percentage);
    }

 }   


import java.util.Scanner;

public class GradeAddEncryptAndDecrypt { 
    public static void main(String[] args){
    char grade = 'A';
    //After encrypting 
    grade = (char)(grade + 8);
    System.out.println("After encrypting");
    System.out.println(grade);

    //After decrypting
grade = (char)(grade-8);
System.out.println("After decryping");
System.out.println(grade);

}
}
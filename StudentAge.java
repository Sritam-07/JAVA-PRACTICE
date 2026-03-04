import java.util.*;
class Setting{
   private int age;
   public void setAge(int age){
    if(age>=0){
        this.age = age;
    }
    else{
        System.out.println("Age cannot be negative.");
        System.exit(0);
    }
   }
    public int getAge(){
        return age;
    }

   }

public class StudentAge {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age you want to store.");
        int n = sc.nextInt();
        Setting s = new Setting();
        s.setAge(n);
        System.out.println("The age is : "+s.getAge());
    }
    
}

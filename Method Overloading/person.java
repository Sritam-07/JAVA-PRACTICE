import java.util.Scanner;

public class person {
   
    String fname;
    String lname;
    String fullName,jobTitles,Empid;

    void getFirstName(String fullName){
        int spaceIndex = fullName.indexOf(' ');
        if(spaceIndex!=-1){
             fname =  fullName.substring(0,spaceIndex);
        }
       
    }
    void getLastName(String fullName){
         int spaceIndex = fullName.indexOf(' ');
        if(spaceIndex!=-1){
             lname =  fullName.substring(spaceIndex + 1);
        }
         System.out.println("The last name is:"+lname);
       
       
    }
    public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter the employee full name:");
        String fullName= sc.nextLine();
        employee e = new employee();
        e.fullName = fullName;
        e.getEmployeeId();
        e.getFirstName(fullName);
        e.getLastName(fullName,sc);
        e.getLastName(fullName);
        e.display();
    }
    
}

class employee extends person{
  void getEmployeeId() {  
       
    }

   void getLastName(String fullName, Scanner sc){
        int spaceIndex = fullName.indexOf(" ");
        if(spaceIndex!=-1){
             lname =  fullName.substring(spaceIndex + 1);
        }
       
        System.out.println("Enter the employee titel:");
        jobTitles = sc.nextLine();
        System.out.println("Enter the employee id");
        Empid = sc.nextLine();
    }

    void display(){
        
             System.out.println("The employee name is :"+fullName);
        System.out.println("The employee first name is :"+fname);
        System.out.println("The employee last name is :"+lname);
        System.out.println("The employee id is :"+Empid);
        System.out.println("The employee titel is :"+jobTitles);

       

    }

}
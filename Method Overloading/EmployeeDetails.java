class Employee{
    String name = "Ramesh";
    int emp_id = 101;
}
public class EmployeeDetails extends Employee{
    void printDetails(){
        System.out.println("Employee name is:"+name);
        System.out.println("EmployeeId :"+emp_id);
    }

    public static void main(String[] args){
        EmployeeDetails e = new EmployeeDetails();
        e.printDetails();
    }
}

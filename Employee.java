class Employee1{
    int salary; 
    String name;
    public int getSalary(){
        return salary;
    }
    public String getName(){
        return name;
    }
    public void setName(String n) {
        name = n;
    }
    public void display(){
     System.out.println("The name is : "+name);
     System.out.println("The salary is : "+salary);
     System.out.println("The name is : "+name);

    }
    
}
public class Employee{
    public static void main(String[] args){
        Employee1 ob = new Employee1();
        ob.salary = 8456;
        ob.name = "Sritam Das";
        ob.getSalary();
        ob.getName();
        ob.setName("Sritam Das");
        ob.display();
    }

} 

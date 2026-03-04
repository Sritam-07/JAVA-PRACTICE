package Method;
public class Employee2{
    private String ename;
    private int id;
    Employee2(String ename ,int id){
        this.ename = ename;
        this.id = id;
    }

    public String getName() {
        return ename;
    }
    public int getId() {
        return id;
    }
    public void print() {
        System.out.println(id);
        System.out.println(ename);
    }
}

class Details{
    public static void main(String args[]) {
        Employee2 e = new Employee2("Sritam" , 100);
        Employee2 e1 = new Employee2("Rohit",100087863);
        e.getId();
        e.getName();
        e.print();
        e1.getId();
        e1.getName();
        e1.print();
    }
}

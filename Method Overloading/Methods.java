public class Methods {
    static void print(){
        System.out.println("static method");
    }
    public static void main(String[] args) {
        print();
        Methods m = new Methods();
        m.print1();
    }
    void print1(){
    System.out.println("instance method");
}
}





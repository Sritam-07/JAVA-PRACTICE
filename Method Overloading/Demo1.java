class constructor1{
    String name;
    int id;
    constructor1(String name , int id){
        this.id = id;
        this.name = name;
    }
    void print(){
        System.out.println("Name is:"+name+" id is:"+id);
    }
}
class constructor2 extends constructor1{
    constructor2(String name , int id){
        super(name , id);
    }
    void print(){
        System.out.println("Name is:"+name+" id is:"+id);
    }

}

class Demo1{
    public static void main(String [] args){
        constructor1 c1 = new constructor1("Sritam", 110);
        c1.print();
        constructor2 c2 = new constructor2("rohit",112);
        c2.print();
    }
}


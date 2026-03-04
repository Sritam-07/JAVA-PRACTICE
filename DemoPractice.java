// class practiceCycleTest{
//     int a,b;
//     practiceCycleTest(int a , int b){
//         this.a = a;
//         this.b = b;
//     }

//     void display(){
//         System.out.println(a+" "+b);
//     }
// }

// class DemoPractice extends practiceCycleTest{
//     DemoPractice(int a , int b){
//         super(a, b);
//         super.display();
//     }
//     void show(){
//         System.out.println(super.a);
//     }
//     public static void main(String[] args) {
//         DemoPractice d = new DemoPractice(10,20);
//         d.show();
//     }

// }

// import java.io.BufferedOutputStream;
// import java.io.FileOutputStream;
// import java.io.FileWriter;
// import java.io.IOException;
// import java.io.ObjectOutputStream;
// import java.io.Serializable;

// class DemoPractice implements Serializable{
//     int a;
//     String b;
//     DemoPractice(int a , String b){
//         this.a = a;
//         this.b = b;
//     }
//     void writeToFile(){
//           try{
//         FileOutputStream fout = new FileOutputStream("data.ser");
//         ObjectOutputStream oos = new ObjectOutputStream(fout);
//         oos.writeObject(this);
//         oos.close();

//         FileWriter fw = new FileWriter("data.txt");
//         fw.write("a: "+ this.a +", b:"+this.b);
//         fw.close();
//         System.out.println("Data Written successfully");
//     }catch(IOException e){
//         e.printStackTrace();
//     }

//     }
//    public static void main(String[] args) {
//         DemoPractice obj = new DemoPractice(10, "Hello");
//         obj.writeToFile();
//     }

// }

// import java.io.FileInputStream;
// import java.io.FileOutputStream;
// import java.io.FileReader;
// import java.io.FileWriter;
// import java.io.IOException;
// import java.io.ObjectOutputStream;
// import java.io.ObjectInputStream;
// import java.io.Serializable;

// class DemoPractice implements Serializable {
//     int a;
//     String b;

//     DemoPractice(int a, String b) {
//         this.a = a;
//         this.b = b;
//     }

//     void serialization() {
//         try {
//             FileOutputStream fout = new FileOutputStream("document.txt");
//             ObjectOutputStream fw = new ObjectOutputStream(fout);
//             fw.writeObject(this);

//             System.out.println("Successfully Written");
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }

//     void deserializarion() {
//         try {
//             FileInputStream fin = new FileInputStream("document.txt");
//             ObjectInputStream fr = new ObjectInputStream(fin);
//             DemoPractice demo = (DemoPractice) fr.readObject();
//         } catch (IOException | ClassNotFoundException e) {
//             e.printStackTrace();
//         }

//     }

//     public static void main(String[] args) {
//         DemoPractice d = new DemoPractice(10, "hello goodmorning ji");
//         d.serialization();
//         d.deserializarion();
//     }
// }

// abstract class Demo{
//     int a , b;
//     abstract void input();
//     abstract void display();
// }
// class DemoPractice extends Demo{
//     public void input(){
//         a = 5;
//         b= 10;
//     }
//     public void display(){
//         System.out.println("a: "+a+", b:"+b);
//     }
//     public static void main(String[] args) {
//         DemoPractice d = new DemoPractice();
//         d.input();
//         d.display();
//     }
// }
// public interface Demo {
//     int a = 0,b = 0;
//     void input();
//     void display();
// }
// class DemoPractice implements Demo{
//     int a , b;
//     public void input(){
//         a = 5;
//         b = 10;
//     }
//     public void display(){
//         System.out.println(a+" "+b);
//     }
//     public static void main(String[] args) {
//         DemoPractice d = new DemoPractice();
//         d.input();
//         d.display();
//     }
// }

// public interface DemoPractice {
//     int a = 10;
//     void input(int p);
// }

// public interface InnerDemoPractice {
//     int b = 30 ;
//     void display();
// }

// class demo implements DemoPractice,InnerDemoPractice{
//     int p;
//     public void input(int p){
//         this.p = p;
//     }

//     public void display(){
//         System.out.println(a+" "+b+" "+p);
//     }
//     public static void main(String[] args) {
//         demo d = new demo();
//         d.input(300);
//         d.display();
//     }
// }

// public interface DemoPractice {
//     void findArea(double l , double b);
// }
// public interface InnerDemoPractice {
//     void findPerimeter(double l , double b);
// }

// public interface InnerDemoPractice_1 extends DemoPractice,InnerDemoPractice{
//    void display();
// }

// class demo implements InnerDemoPractice_1{
//      double l , b , area , perimeter; 
//       public void findArea(double l , double b){
//         area = l * b ;
//     }
//     public void findPerimeter(double l , double b){
//         perimeter = 2*(l+b);
//     }

//     public void display(){
//         System.out.println("area = "+area +"perimeter = "+perimeter);
//     }
//     public static void main(String[] args) {
//         demo d = new demo();
//         d.findArea(5, 4);
//         d.findPerimeter(5, 4);
//         d.display();
//     }
// }

// class DemoPractice{
//     public static void main(String[] args) {
//         int a = 10
//         Integer b = new Integer(a);
//         System.out.println("Autoboxing :" + b);

//         Integer c = 20;
//         int d = c;
//         System.out.println("Unboxing :" + d);
//     }
// }

class DemoPractice{
    public static void main(String[] args) {
        //Autoboxing
        int a = 10;
        Integer b = new Integer(a);

        Integer c  = new Integer(20);
        int d = c;
    }
}
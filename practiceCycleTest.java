// public class practiceCycleTest {
//     public static void main(String[] args) {
//          int k = 0;
//     int arr[][] = new int[4][];
//     arr[0] = new int[4];
//     arr[1] = new int[2];
//     arr[2] = new int[4];
//     arr[3] = new int[5];
//     int i , j;
//     for(i = 0;i<arr.length;i++){
//         for( j = 0;j<arr[i].length;j++){
//             arr[i][j] = k;
//             k++;
//         }
//     }

//    for(i = 0;i<arr.length;i++){
//         for(j = 0;j<arr[i].length;j++){
//             System.out.print(arr[i][j]+" ");
//         }
//          System.out.println();
//     }
//     }

// }
// class practiceCycleTest{
//     static int a = 10;
//     static int b = 15;
//     static int input(int a,int b){
//          if(a>b){
//             return a;
//         }
//         else{
//             return b;
//         }

//     }

//     void display(){
//        int big = practiceCycleTest.input(a,b);
//        System.out.println("The biggest number is :"+big);
//     }

//     public static void main(String[] args) {
//         input(a, b);
//         practiceCycleTest p = new practiceCycleTest();
//         p.display();

//     }

// }

//Reversing an string
// import java.util.Scanner;
// public class practiceCycleTest {
//     void checkPalliandromeString(String str){
//         String org = str;
//         String rev = "";
//         for(int i = str.length()-1; i>=0;i--){
//             rev = rev + str.charAt(i);
//         }
//         if(rev.equals(org)){
//             System.out.println("The string is  palliandrome");
//         }else{
//             System.out.println("String is not palliandrome");
//         }

//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a string to check for pallindrome");
//         String str = sc.nextLine();
//         practiceCycleTest p = new practiceCycleTest();
//         p.checkPalliandromeString(str);
//         sc.close();
//     }
// }

// public class practiceCycleTest{
//     int a,b;
//     practiceCycleTest(){
//         this(10);
//         System.out.println("Zero argument constructor");
//     }
//     practiceCycleTest(int a){
//         this.a = a;
//         System.out.println("One argument constructor");
//     }
//     void input(int a,int b){
//         this.a = a;
//         this.b = b;
//     }

//     void display(){
//         this.input(100, 200);
//         System.out.println("the value of a ="+ a +"and b is ="+b);
//     }

//     public static void main(String[] args) {
//         practiceCycleTest p = new practiceCycleTest();
//         p.display();
//     }
// }

// public class practiceCycleTest {
//     int p;

//     practiceCycleTest(int p) {
//         this.p = p;
//     }

//     void print() {
//         System.out.println("The value is:" + p);
//     }

//     public static void main(String[] args) {
//         practiceCycleTest d[] = new practiceCycleTest[5];
//         d[0] = new practiceCycleTest(10);
//         d[0].print();
//         for (int i = 1; i < 4; i++) {
//             d[i] = new practiceCycleTest(100);
//             d[i].print();
//         }

//     }

// }

// public class practiceCycleTest{ 
//     public static void main(String [] args){
//         int arr[][] = new int[3][];
//         arr[0] = new int[4];
//         arr[1] = new int[3];
//         arr[2] = new int[4];
//         int k = 0;
//         for(int i = 0 ;i < arr.length;i++){
//             for(int j = 0;j<arr[i].length;j++){
//                 arr[i][j] = k;
//                 k++;
//             }
//         }

//         for(int i = 0 ;i < arr.length;i++){
//             for(int j = 0;j<arr[i].length;j++){
//                 System.out.print(arr[i][j]+" ");
//             }
//             System.out.println();
//         }


//     }
// }

// public class practiceCycleTest{
//     int a,b,c;
//     practiceCycleTest(int a, int b , int c){
//         this.a = a;
//         this.b = b;
//         this.c = c;
//     }

//     void print(){
//         System.out.println("a="+a + "b="+b+"c ="+c);
//     }

//     public static void main(String[] args) {
//         practiceCycleTest p[] = new practiceCycleTest[4];
//         p[0] = new practiceCycleTest(40,50,70);
//         p[0].print();
//         for(int i = 1; i<3;i++){
//             p[i] = new practiceCycleTest(69,60,77);
//             p[i].print();
//         }
//     }
// }

//use of super keyword :- 1. to refer parent class instance varaibale , 2.to refer parent class methods , 3. to refer parent class constructor



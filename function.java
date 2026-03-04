// import java.util.*;

// public class function {
//     static int a;
//     static int b;

//     void input() {
//         Scanner sc = new Scanner(System.in);
//         a = sc.nextInt();
//         b = sc.nextInt();
//     }

//     public static void display(int a, int b) {
//         if (a > b) {
//             System.out.println("The bigger is" + a);
//         } else {
//             System.out.println("The bigger is" + b);
//         }

//     }

//     public static void main(String[] args) {
//         function ob = new function();
//         ob.input();
//         display(a,b);
//     }
// }

// class function{
//     public static void main(String[] args){
//         int a[][] = new int[3][];
//         a[0] = new int[3];
//         a[1] = new int[2];
//         a[2] = new int[4];
//         int i , j , k =1;
//         for(i = 0;i<a.length;i++){
//             for(j = 0 ; j<a[i].length;j++){
//                 a[i][j] = k;
//                 k++;
//             }
//         }

//         for(i = 0 ;i<a.length;i++){
//             for(j = 0 ; j<a[i].length;j++){
//                 System.out.print(a[i][j]+" ");
//             }
//             System.out.println();
//         }
//     }
// }

// class function {
//     public static void main(String[] args) {
//         int arr[][] = new int[4][];
//         arr[0] = new int[5];
//         arr[1] = new int[4];
//         arr[2] = new int[7];
//         arr[3] = new int[9];
//         int i, j, p = 1;
//         for (i = 0; i < arr.length; i++) {
//             for (j = 0; j < arr[i].length; j++) {
//                 arr[i][j] = p;
//                 p++;
//             }
//         }

//         for (i = 0; i < arr.length; i++) {
//             for (j = 0; j < arr[i].length; j++) {
//                 System.out.print(arr[i][j]+" ");
//             }
//             System.out.println();
//         }
//     }
// }

// import java.util.*;
// class function{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the number you want to see the numbers:");
//         int num = sc.nextInt();
//         for(int i = 0 ; i <=num;i++){
//             if(i%3 == 0){
//                   System.out.println(i);
//             }
          
//         }

//     }
// }

//wap to create command line arrguments which read two integers,two double numbers,two float and print the largest among integer,double and folat separately

// class function{
//     public static void main(String[] args){
//         int a,b;
//         double c,d;
//         float e,f;
//          a = Integer.parseInt(args[0]);
//         b = Integer.parseInt(args[1]);
//         c = Double.parseDouble(args[2]);
//         d = Double.parseDouble(args[3]);
//         e = Float.parseFloat(args[4]);
//         f = Float.parseFloat(args[5]);
//         if(a>b){
//             System.out.println("The largest is :"+a);
//         }else{
//              System.out.println("The largest is :"+b);
//         }
        
        
//         if(c>d){
//             System.out.println("The largest is :"+c);
//         }else{
//              System.out.println("The largest is :"+d);
//         }
         
//         if(e>f){
//             System.out.println("The largest is :"+e);
//         }else{
//              System.out.println("The largest is :"+f);
//         }

//     }
// }
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
class  function{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int a;
        int b;
        double c;
        double d;
        float e;
        float f;
        System.out.println("Enter two integers:");
        a=Integer.parseInt(br.readLine());
        b=Integer.parseInt(br.readLine());
        System.out.println("Enter two double:");
        c=Double.parseDouble(br.readLine());
        d=Double.parseDouble(br.readLine());
        System.out.println("Enter two Float:");
        e=Float.parseFloat(br.readLine());
        f=Float.parseFloat(br.readLine());
        System.out.println(a+" "+b+" "+c+" "+d+" "+e+" "+f+" ");
        
        
    }

}
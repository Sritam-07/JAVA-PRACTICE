// import java.util.*;
// public class Assignment {
//     public static void main(String[] args){
//         System.out.println("Enter 3 numbers to avg:");
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();
//         Assignment ob = new Assignment();

//         int result =  ob.Average(a,b,c);
//         System.out.print("The avg is: "+result);
//     }

//     int Average(int a, int b, int c){
//         int avg = (a+b+c)/3;
//         return avg;

//     }
// }

//Q.2 Sum of all the odd numbers up to n.
// import java.util.*;

// class Assignment {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         Assignment ob = new Assignment();
//         int res = ob.SumOddTerms(n);
//         System.out.println("The sum of all the Odd numbers are:" + res);

//     }

//     int SumOddTerms(int n) {
//         int sum = 0;
//         for (int i = 1; i <= n; i++) {
//             if ((n % i) != 0) {
//                 sum += i;
//             }
//         }
//         return sum;
//     }
// }

//Q.3 Write a function program that takes 2 numbers and gives the greatest of the two

// import java.util.*;
// public class Assignment{
//     public static void main(String[] args){
//         Scanner sc = new Scanner (System.in);
//         int a =sc.nextInt();
//         int b = sc.nextInt();
//         Assignment ob =new Assignment();
//         int res = ob.Greatest(a,b);
//         System.out.println("The greatest number is "+res);

//     }

//     int Greatest(int a , int b){
//         if(a>b){
//             return a;
//         }
//         else{
//             return b;
//         }
//     }
// }
//Q.4 Write a function that takes in the radius as input and returns the circumference of a circle
// import java.util.*;

// public class Assignment {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("ENTER THE CIRCUMFERENCE OF THE CIRCLE.");
//         double r = sc.nextDouble();
//         Assignment ob = new Assignment();
//         double res = ob.Circumference(r);
//         System.out.println("The circumference is:"+res);

//     }

//     double Circumference(double r){
//         double c = 2*3.14*r;
//         return c ;
//     }

// }

//Q.5 Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered. 

// import java.util.*;

// class Assignment {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         Assignment ob = new Assignment();
//         int n;

//         do {
//             System.out.println("Enter a number:");
//             int a = sc.nextInt();
//             ob.Check_num(a);
//             System.out.println("DO you want to continue (yes(1)) or (No(0))");
//             n = sc.nextInt();

//         } while (n != 0);
//     }

//     int positive_count = 0;
//     int negative_count = 0;
//     int zeros = 0;

//     void Check_num(int a) {

//         if (a > 0) {
//             positive_count++;
//         } else if (a < 0) {
//             negative_count++;
//         } else {
//             zeros++;
//         }
//         System.out.println("The Total Positive numbers are :" + positive_count);
//         System.out.println("The Total negative numbers are :" + negative_count);
//         System.out.println("The Total zero numbers are :" + zeros);
//     }
// }

//Q.6 Two numbers are entered by the user, x and n. Write a function to find the value of one number raised to the power of another i.e. xn.

// import java.util.*;
// class Assignment{
//     public static void main(String[] args){
//         Scanner sc =new Scanner(System.in);    
//         System.out.println("Enter a number and the power which you want to be raised like(x^n)");
//         double x =sc.nextDouble();
//         double n= sc.nextDouble();
//         Assignment ob =new Assignment();
//         double result = ob.Power(x,n); 
//         System.out.println("The Result is:"+result);
//     }


//     double Power(double x,double n){
//         double val = Math.pow(x,n);
//         return val;
//     }
// }

//Q.7 Write a program to print Fibonacci series of n terms where n is input by user :
// 0 1 1 2 3 5 8 13 21 ..... 
// In the Fibonacci series, a number is the sum of the previous 2 numbers that came before it.

// import java.util.*;
// class Assignment{
//     public static void main(String[] args){
//         Scanner sc = new Scanner (System.in);
//         System.out.println("Enter the number you want to find the terms of fibonacci.");
//         int n = sc.nextInt();
//         Fibonacci(n);
//     }

//     public static void Fibonacci(int n){
//         int firstTerm = 0 ;
//         int secondTerm = 1;
//         int thirdTerm;
//         System.out.print(firstTerm+" ");
//         for(int i = 3;i<=n;i++){
//         thirdTerm = firstTerm+secondTerm;
//         firstTerm = secondTerm;
//         secondTerm =thirdTerm;
//         thirdTerm=firstTerm;
//          System.out.print(thirdTerm+" ");
//         }
//     }
// }

//to check using "==" & ".equals()" in java
// class Assignment{
//     public static void main(String[] args){
//        String s1 = new String("Sritam");
//        String s2 = new String("Sritam");
//        System.out.println(s1==s2);//false (different memory addresses)
//        System.out.println(s1.equals(s2));// true (content is same)

//       //    String s1 = new String("Sritam");
//       //  String s2 = new String("Sritam");
//        System.out.println(s1==s2);//false (different memory addresses)
//        System.out.println(s1.equals(s2));// true (content is same) 
// //so my question is can we declare sting by new method then we will have different memory is we dont or do like String s1 = "Sritam",String s2 = "Sritam" why these are different
//     }
// }

// import java.util.Scanner;
// class Assignment{
//   public static void main(String[] args){
//     Scanner sc = new Scanner(System.in);
//     int num = sc.nextInt();
//     for(int i = 1; i<=num ;i++){
//       for(int j = num;j>=i;j--){
//         System.out.print("*");
//       }
//       System.out.println();
//     }

//      for(int i = num-1; i>=1 ;i--){
//       for(int j = num;j>=i;j--){
//         System.out.print("*");
//       }
//       System.out.println();
//   }
// }
// }

// class Assignment{
//   public static void main(String[] args){
//     String a = args[0];
//     String b = args[1];
//     String c = args[2];

//     System.out.print(a.charAt(0)+"."+b.charAt(0)+"." +c);
//   }
// }
//printing jagged array .
public class Assignment {
  public static void main(String[] args){
    int arr[][]= new int[3][];
    arr[0] = new int[3];
    arr[1] = new int[4];
    arr[2] = new int[2];
    int k = 0;
    for(int i = 0;i<arr.length;i++){
      for(int j = 0 ;j<arr[i].length;j++){
        arr[i][j] = k;
        k++;
      }
    }
//printing the array.
     for(int i = 0;i<arr.length;i++){
      for(int j = 0 ;j<arr[i].length;j++){
        System.out.print(" "+ arr[i][j] );
      }
      System.out.println();
    }

  }
}
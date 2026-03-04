// import java.util.Scanner;
// class Recursive{
//     public static void main(String args[]){
//         System.out.println("Enter the name you want to print :");
//         String name = "Sritam";
//         Recursive r = new Recursive();
//         int n = 5000;
//         r.printRecursive(n, name);
        
//     }

//     void printRecursive(int n , String name){
//         if(n<0 || n>4800)
//             return;
//         else{
//             System.out.println("name is "+name);
//             printRecursive(n-1, name);
//         }
//     }
// }

import java.util.Scanner;
class Recursive{
    public static void main(String args[]){
        System.out.print("Enter the number you want to print :");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum= printSum(n);
        System.out.println("The sum is : "+sum);
    }
    // static void print(int n){
    //     if(n<0 || n == 0){
    //         return ;
    //     }
            
    //     else{
    //         System.out.println(n+" ");
    //         print(n-1);
    //     }
    // }

    // static void print(int n , int i){
    //     if(i>n)
    //         return;
    //     else{
    //         System.out.println(i+" ");
    //         print(n , i+1);
    //     } 
    // }

    static int printSum(int n){
        if(n<0)
            return 0;
        else{
            return n + printSum(n-1);
        }
    }
}
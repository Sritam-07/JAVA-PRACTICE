// public class practice2 {
//     // shallowCopy
// //     public static void main(String[] args){
// //         int arr_org[] = {1,2,3,4,5};
// //         int arr_copy[] = arr_org; // Shallow copy
// //         arr_copy[0] = -99; // Modifying the copied array
// //         for(int num : arr_org){
// //              System.out.print(num +","); // This will show the change in the original array
// //         }
// //     }

// // Deep Copy
// public static void main(String[] args){
//     //     int arr_org[] = {1,2,3,4,5};
//     //     int copy_Arr[] = new int[arr_org.length]; // Deep copy
//     //     int k = 0;
//     //     for(int i: arr_org){
//     //         copy_Arr[k] = arr_org[k];
//     //         k++; // Copying elements to the new array
//     //     }
//     //     copy_Arr[0] = -99; // Modifying the original array
//     //     for(int num : copy_Arr){
//     //         System.out.print(num +","); // This will show the copied array
//     //     }

//     // }

//   int source[] ={1,2,3,4,5,6};
//   int destination[] = new int[source.length];
//   System.arraycopy(source,3, destination, 0, 3);
//   System.arraycopy(source,0, destination, 3, 3);
//   for(int num :destination){
//     System.out.println(num);

//   }
  




// }

// }
// import java.util.*;
// class practice2{
//     public static void main(String[] args){
// //         Scanner sc = new Scanner(System.in);
// //         System.out.println("Enter the Two numbers :");
// //         int a = sc.nextInt();
// //         int b = sc.nextInt();
// //         int res=0;
// //         char choice;
            
// //             do{
// //                 System.out.println("Enter the choice you want to do :");
// //                 System.out.println("+");
// //                 System.out.println("-");
// //                 System.out.println("*");
// //                 System.out.println("/");
// //                 System.out.println("%");
// //                 System.out.println("Press e to Exit");


// //                  choice = sc.next().charAt(0);

// //             switch(choice){
// //                 case '+':
// //                 res = a+b;
// //                 break;

// //                 case '-':
// //                 res = a-b;
// //                 break;

// //                 case '*':
// //                 res = a*b;
// //                 break;

// //                 case '/':
// //                 res = a/b;
// //                 break;

// //                 case '%':
// //                 res = a%b;
// //                 break;
                
// //                 default:
// //                 System.out.println("Invalid Choice");
// //                 break;
// //             }

// //             System.out.println("The"+ choice + "of the two numbers is : " +res);

                
// //             }while(choice!='e');
           
            
// //     }
// // }
//     }
// }


// class practice2{
//     public static void main(String[] args){
//         for(int i = 1; i<=4 ; i++){
//             for(int j = 1;j<=5 ; j++){
//                 System.out.print("*");
//             }
//             System.out.print("\n");
//         }
        
//     }
// }
// import java.util.*;
// class practice2{
//     public static void main(String[] args){
//         System.out.println("Enter the rows and the columns :");
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int m = sc.nextInt();
//     for(int i = 1;i<=n ; i++){
//         for(int j = 1;j<=m;j++){
//             if(i==1 || j == 1 || i == n || j == m){
//                 System.out.print("*");
//             }
//             else{
//                 System.out.print(" ");
//             }
//         }
//      System.out.println(" ");

        
//     }
//     }

// }

// import java.util.*;
// class practice2{
//     public static void main(String[] args){
//         System.out.println("Enter the rows");
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//       //upper half
//     for(int  i =1 ;i <= n; i++){
//         for(int j = 1; j<=i;j++){
//             System.out.print("*");
//     }
//         for(int  j =1; j<=2*(n-i) ; j++){
//             System.out.print(" ");
//         }

//         for(int j = 1;j <= i;j++){
//             System.out.print("*");
//         }
//     System.out.print("\n");
// }
// //lower half

// for(int  i =n ;i >= 1; i--){
//         for(int j = 1; j<=i;j++){
//             System.out.print("*");
//     }
//         for(int  j =1; j<=2*(n-i) ; j++){
//             System.out.print(" ");
//         }

//         for(int j = 1;j <= i;j++){
//             System.out.print("*");
//         }
//     System.out.print("\n");
// } 
// }
// }


import java.util.*;
class practice2{
    public static void main(String[] args){
         System.out.println("Enter the rows");
         Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();
         //upper diamond part 
         for(int i = 1 ;i<=n;i++){
            for(int j = 1; j<=n-i;j++){
                System.out.print(" ");            
            }

            for(int j=1;j<=(2*i)-1;j++){
                System.out.print(" *");
            }
            System.out.println();

         }
//lower part
         for(int i = n;i>=1;i--){
            for(int j = 1; j<=n-i;j++){
                System.out.print(" ");            
            }

            for(int j=1;j<=(2*i)-1;j++){
                System.out.print(" *");
            }
            System.out.println();

         }

    }
}
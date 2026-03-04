// // import java.util.*;
// // public class Array {
// //     public static void main(String[] args){
// //         Scanner sc = new Scanner(System.in);
// //         int arr[][] = new int[3][4];
// //         int newArr[] = new int[12];
// //         int i,j;
// //         int k =0;
// //         System.out.println("Enter 12 elements into the array");
// //         for(i = 0 ;i<3;i++){
// //             for( j =0 ;j<4;j++){
// //                 arr[i][j] = sc.nextInt();
// //             }

// //         }
// //         System.out.println("The elements in the 2d array are:");
// //         for(i = 0 ;i<3;i++){
// //             for( j =0 ;j<4;j++){
// //                 System.out.print(arr[i][j]+" ");
// //             }
// //             System.out.println();
// //         }

// //         for(i = 0 ;i<3;i++){
// //             for( j =0 ;j<4;j++){
// //                 if(arr[i][j]%2 == 0){
// //                     newArr[k]=arr[i][j];
// //                     k++;
// //                 }
// //             }
// //         }

// //         System.out.println("Even elements are:");
// //         for ( i = 0; i < k; i++) {
// //             System.out.print(newArr[i] + " ");
// //         }

// //     }

// // }
// //jagged matrix
// class Array{
//     public static void main(String[] args){
//         int jaggedMatrix[][] = new int[3][];
//         jaggedMatrix[0] = new int[4];
//         jaggedMatrix[1] = new int[3];
//         jaggedMatrix[2] = new int[5];

//         int k = 0;
//         for(int i = 0;i<jaggedMatrix.length;i++){
//             for(int j = 0 ;j<jaggedMatrix[i].length;j++){
//                 jaggedMatrix[i][j] = k;
//                 k++;
//             }
//         }

//         for(int i = 0 ;i<jaggedMatrix.length;i++){
//             for(int j = 0; j<jaggedMatrix[i].length;j++){
//                 System.out.print(jaggedMatrix[i][j]+" ");
//             }
//             System.out.println();
//         }

//     }
// }

import java.util.*;

class Array {
    public static void main(String[] args) throws ArrayIndexOutOfBoundsException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row and column for the matrix 1 :");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();

        int one[][] = new int[r1][c1];

        System.out.println("Enter" + (r1 * c1) + "elements in the matrix");

        for (int i = 0; i < r1; i++) {

            for (int j = 0; j < c1; j++) {

                one[i][j] = sc.nextInt();

            }
        }

        int r2, c2;
        System.out.println("Enter the row and column for the matrix:");

        r2 = sc.nextInt();
        c2 = sc.nextInt();

        int two[][] = new int[r2][c2];

        System.out.println("Enter" + (r2 * c2) + "elements in the matrix 2");

        for (int i = 0; i < r2; i++) {

            for (int j = 0; j < c2; j++) {

                two[i][j] = sc.nextInt();

            }
        }

        if(c1 != r2){
            System.out.println("Invlaid input");
            return;
        }


        int prod[][] = new int[r1][c2];
        for(int i = 0; i < r1 ; i++){
            for(int j = 0 ; j < c2 ; j++){
                for(int k = 0 ; k < c1 ; k++){
                    prod[i][j]+= one[i][k]*two[k][j];
                }
            }

        }

         for (int i = 0; i < r1; i++) {

            for (int j = 0; j < c2; j++) {
                System.out.print(prod[i][j]+" ");
            }
            System.out.println();
        }



    }
}
// public class practice {
//     //problem  1
//     // public void multiplcation(int n){
//     //     for(int i =1 ; i <= 10;i++){
//     //         System.out.format("%d x %d = %d\n",n,i,n*i);
//     //     }

//     // }
//     public static void main(String[] args){
//        practice p = new practice();
//         // p.multiplcation(6);
//         // p.print(5);
//     //    System.out.println(recursiveSum(3)); 
//     // p.printpattern(4);
// //    System.out.println(fibb(5));
// printRec(3);

//     }

//     // public void print(int n){
//     //     for(int i = 0 ; i< n ;i++){
//     //         for(int j = 0 ; j<i;j++){
//     //             System.out.print("*");
//     //         }
//     //         System.out.println();
//     //     }
//     // }

// //     static int recursiveSum(int n ){
// //     if(n==1){
// //         return 1;
// //     }
// //     return recursiveSum(n-1)+n;
// // }

// // public void printpattern(int n){
// //     for(int i = 0 ; i<n ; i++){
// //         for(int j = n ; j>i ; j--){
// //             System.out.print("*");
// //         }
// //         System.out.println();

// //     }
// // }

// // static int fibb(int n){
// //     // if(n == 1){
// //     //     return 0;
// //     // }
// //     // else if(n == 2){
// //     //     return 1;
// //     // }
// //     if(n==1 || n == 2){
// //         return n-1;
// //     }
// //     else{
// //         return fibb(n-1)+fibb(n-2);
// //     }
// // }

// static void printRec(int n){
//     if(n==0) return;
    
//         for(int i = 0 ; i<n ; i++){
//             System.out.print("*");
//          }
//          System.out.println();
//     printRec(n-1);

// }

// }

interface demo{
    void input(int p);
   
}

interface demo1{
     void display();
}

class practice implements demo,demo1{

    public static void main(String[] args){
        practice p = new practice();
        p.input(30);
       demo2 d = new demo2();
        d.display();
        demo3 d1 = new demo3();
        d1.input(60);
        d1.display();
    }
      public  void display(){
        System.out.println("Hybrid Inheritance");
    }

   public void input(int p){
        System.out.println("The cube of the given number is : "+(p*p*p));
    }


}

class demo2 extends practice{

}

class demo3 extends practice{

}

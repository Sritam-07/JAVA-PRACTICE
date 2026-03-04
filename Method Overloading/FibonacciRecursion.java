public class FibonacciRecursion {
    public static  int fibb(int n){
        if(n == 0){
            return 0;
        }
        else if (n == 1){
            return 1;
        }
        else{
            return fibb(n-1)+fibb(n-2);
        }
    }

    public static void main(String [] args){
        FibonacciRecursion f = new FibonacciRecursion();
        for(int i = 0; i<5; i++){
              System.out.print(fibb(i)+" ");
        }
    }
}

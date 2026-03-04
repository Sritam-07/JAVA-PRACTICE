import java.util.Scanner;
public class MathodOverloading {
   public int ArrayAdd(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the size of array.");
    int n = sc.nextInt();
    int arr1[] = new int[n];
    for(int i =0 ;i<n;i++){
        arr1[i] = sc.nextInt();
    }
    int sum = 0;
    for(int i =0 ;i<n;i++){
        sum+=arr1[i];
    }
    return sum;
   }
    public int add(int x,int y, int z){
        return x+y+z;
    }

     public int add(int x,int y){
        return x+y;
    }
     public double add(double x,double y){
        return x+y;
    }

    void printIntegers(int x){
        System.out.println(x);
    }
    void printDouble(double x){
        System.out.println(x);
    }

    
    public static void main(String[] args){
        MathodOverloading ob = new MathodOverloading();
        int result1 = ob.add(1,2,3);
        ob.printIntegers(result1);
        int result2=ob.add(2,3);
        ob.printIntegers(result2);
        double result3=ob.add(10.5,30.5);
        ob.printDouble(result3);
        int result4 = ob.ArrayAdd(); 
        ob.printDouble(result4);
    }

    
}

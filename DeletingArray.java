import java.util.*;
public class DeletingArray {
    public static void main(String[] args){
        System.out.println("Enter the size of the array :");
        Scanner sc = new Scanner(System.in);
        int size =sc.nextInt();
        int arr[] = new int[size];
        System.out.println("Enter the elements in the array :");
        for(int i = 0;i<size ;i++){
            arr[i] = sc.nextInt();
        }

        
             System.out.println("Enter the Position you want to delete in the array :");
        int pos = sc.nextInt();
        int index = pos-1;
        for(int i = index; i<size-1;i++){
            arr[i] = arr[i+1];
        }


        
       
        System.out.println("Elements after deleting are :");
          for(int i = 0;i<size-1 ;i++){
            System.out.print(arr[i]+" ");
           
        }


    }
    
}

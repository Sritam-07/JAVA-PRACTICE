import java.util.Scanner;
public class duplicatenumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int arr[] = {2,3,1,2,3};
    System.out.println("Enter the duplicate element you want to delete");
    int choice = sc.nextInt();
    duplicatenumber n = new duplicatenumber();
    int result = n.removeDuplicate(choice , arr);
    System.out.println("Element removed successfully is " +choice);
    for(int i = 0 ; i<result ; i++){
        System.out.print(arr[i]);
    }
    }

    int removeDuplicate(int choice , int arr[]){
        int length = arr.length;

        for(int i = length-1 ;i>=0;i--){
            if(choice == arr[i]){
                arr[i] = arr[length-1];
                length--;
            }
            
        }
        return length; 
    }
    
}

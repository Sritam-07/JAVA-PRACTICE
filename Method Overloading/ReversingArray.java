public class ReversingArray {
    void Reverse(int arr[] , int i , int length){
        if(i>=length/2){
            return;
        }
        else{
            int temp = arr[i];
            arr[i] = arr[length-i-1];
            arr[length-i-1] = temp;
            Reverse(arr , i+1 ,length);
        }
    }
    

    public static void main(String args[]){
        int arr[] ={1,2,4,5,6,7};
        int size = arr.length;
        int i = 0;
        ReversingArray r = new ReversingArray();
        r.Reverse(arr , i , size); 
        for(i = 0 ; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}

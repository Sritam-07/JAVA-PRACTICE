public class shallowCopy {
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5};
        int arrCopy[] = arr;
        arrCopy[0] = -99;
        for(int num : arr){
             System.out.print(num +",");//so here is we do shallow copy we get the reference to the original array and any chnage in the array will reflect in the both arrays 

        }
    }
}

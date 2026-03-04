public class deepCopy {
    public static void main(String[] args){
        int source[] ={1,2,3,4,5,6};
        int destination[] = new int[source.length];
        int k =0;
        for (int i : destination) {
            destination[k] = source[k];
            k++;
        }
        destination[0] = 99;
        for (int i : destination) {
            System.out.print(i+",");//here the change in the value of the destination doesnot affect the original array since it makes a new array object  
        }

    }
}

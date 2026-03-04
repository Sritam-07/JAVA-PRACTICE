public class copyArray {
    public static void main(String[] args) {
        int source[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int destination[] = new int[10];
        
        System.arraycopy(source, 5, destination, 0, 5);
        System.arraycopy(source, 0, destination, 5, 5);

        for (int i : destination) {
            System.out.print(i + ",");
        }

    }

}

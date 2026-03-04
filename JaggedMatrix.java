public class JaggedMatrix {
    public static void main(String args[]) {
        int jaggedArr[][] = new int[3][];
        jaggedArr[0] = new int[] { 1, 2, 3 };
        jaggedArr[1] = new int[] { 1, 2 };
        jaggedArr[2] = new int[] { 1, 2, 3, 5 };
        for (int i = 0; i < jaggedArr.length; i++) {
            for (int j = 0; j < jaggedArr[i].length; j++) {
                System.out.print(jaggedArr[i][j] + " ");
            }
            System.out.println();
        }
    }

}

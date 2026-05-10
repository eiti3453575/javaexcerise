public class mat1 {
    public static void main(String[] args) {
        int size = 10;
        int[][] table = new int[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                table[row][col] = (row + 1) * (col + 1);
            }
        }
        for (int row = 0; row < size; row++) {
            System.out.println("-------------------------------------------");
            for (int col = 0; col < size; col++) {
                int temp = table[row][col];
                System.out.print("|");
                if (temp < 10) {
                    System.out.print("  " + temp);
                } else if (temp < 100) {
                    System.out.print(" " + temp);
                } else {
                    System.out.print(temp);
                }
            }
            System.out.println("|");
        }
        System.out.println("-------------------------------------------");
    }
}
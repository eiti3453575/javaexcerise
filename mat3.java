public class mat3 {
    public static int[] sort(int[][]mat) {
        int[] newarray = new int[mat.length * mat[0].length];
        int k = 0;
        for (int row = 0; row < mat.length; row++) {
            for (int col = 0; col < mat[0].length; col++) {
                newarray[k] = mat[row][col];
                k++;
            }
        }
        for (int i = 0; i < newarray.length - 1; i++) {
            for (int j = 0; j < newarray.length - 1 - i; j++) {
                if (newarray[j] > newarray[j + 1]) {
                    int temp = newarray[j];
                    newarray[j] = newarray[j + 1];
                    newarray[j + 1] = temp;
                }
            }
        }
        return newarray;
    }
    public static void main(String[] args) {
            int[][]mat ={ {9,3,5},
                      {4,9,15},
                      {7,2,1}};
            int[]result=sort(mat);
            System.out.println("arr:"+" ");
            for (int i = 0; i < result.length ; i++) {
            System.out.print(result[i]+" ");
        }
    }
}

import java.util.Scanner;
public class GameOfLife {
  static Scanner in=new Scanner(System.in);
    public static int pon(int[][]game,int i,int j){
    int count=0;
        for (int row = i-1; row <=i+1 ; row++) {
            for (int col = j-1; col <=j+1 ; col++) {
                count+=game[row][col];
            }
        }
        return count-game[i][j];
    }
    public static void main(String[] args) {
            int[][] game = new int[22][22];
            int[][] result = new int[22][22];
            int row = -1, coll = -1;
            while (true) {
                System.out.println("enter number of rows and number of columns");
                row = in.nextInt();
                coll = in.nextInt();
                if(row==0 && coll==0){
                    break;
                }
                game[row][coll] = 1;
            }
        int step;
        System.out.println("how step?");
        step = in.nextInt();
        System.out.println("\n--- Initial State ---");
        for (int i = 1; i <= 20; i++) {
            for (int j = 1; j <= 20; j++) {
                System.out.print(game[i][j] == 1 ? "x" : "-");
            }
            System.out.println();
        }
        for (int s = 0; s <step ; s++) {
            for (int i = 1; i < 20; i++) {
                for (int j = 1; j < 20; j++) {
                    int neighbour = pon(game, i, j);
                    if (game[i][j] == 1) {
                        if (neighbour == 2 || neighbour == 3) {
                            result[i][j] = 1;
                        } else {
                            result[i][j] = 0;
                        }
                    } else {
                        if (neighbour == 3) {
                            result[i][j] = 1;
                        } else
                            result[i][j] = 0;
                    }
                }
            }
            System.out.println("--- Step " + (s + 1) + " ---");
            for (int i = 1; i < 20; i++) {
                for (int j = 1; j < 20; j++) {
                    if (result[i][j] == 1) {
                        System.out.print("x");
                    } else {
                        System.out.print("-");
                    }
                }
                System.out.println();
            }
            for (int i = 1; i < 20; i++) {
                for (int j = 1; j < 20; j++) {
                    game[i][j] = result[i][j];
                    result[i][j] = 0;
                }
            }
        }

}
}

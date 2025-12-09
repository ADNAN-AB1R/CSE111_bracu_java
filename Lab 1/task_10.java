import java.util.Scanner;

public class task_10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr2D = {{0, 0, 10, 0, -1},
        {0, -1, 0, 0, -1},
        {-1, 0, -1, 0, 0},
        {0, -1, 7, 0, -1},
        {0, -1, 0, -1, 0}
        };
        System.out.println("Initial Map:");
        printMap(arr2D);
        int row = arr2D.length;
        int col = arr2D[0].length;
        int row_pos = -1, col_pos = -1;
        for (int i = 0; i < arr2D.length; i++) {
            for (int j = 0; j < arr2D[i].length; j++) {
                if (arr2D[i][j] == 7) {
                    row_pos = i;
                    col_pos = j;
                }
            }
        }

        int turns = 5;
        while (turns > 0) {
            int new_row = row_pos, new_col = col_pos;
            System.out.printf("Enter move %d: ", (6 - turns));
            String inp = sc.nextLine();
            if (inp=="UP") {
              new_row--;
              }
            else if (inp=="DOWN") {
              new_row++;
              }
            else if (inp=="LEFT") {
              new_col--;
            }
            else if (inp=="RIGHT") {
              new_col++;
            }
            if (new_row <0 || new_row>= arr2D.length || new_col< 0 || new_col>= arr2D[0].length) {
                System.out.println("You moved outside the grid.");
            }
            if (arr2D[new_row][new_col] == -1) {
                System.out.println("You stepped on a mine!");
            }
            if (arr2D[new_row][new_col]==10) {
                System.out.println("Treasure found! You win");
            }
            arr2D[row_pos][col_pos] = 0;
            arr2D[new_row][new_col] = 7;
            row_pos = new_row;
            col_pos = new_col;
            System.out.println("Current state:");
            printMap(arr2D);
            turns--;
        }
        if (turns == 0) {
            System.out.println("Failed to find the treasure.");
        }
    }

    public static void printMap(int[][] arr) {
        // To-do: print the 2D grid
    }
}
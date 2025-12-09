import java.util.*;
public class task_08 {

    public static void main(String[] args) {
        int row; // declaration
        Scanner sc= new Scanner(System.in);
        System.out.println("Please enter the no of rows of the array: ");
        row = sc.nextInt(); //initialize -->
        System.out.println("Please enter the no of cols of the array: ");
        int col = sc.nextInt();
        int arr [] [] = new int[row][col];//array initialization

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int arr2 [] = new int[row * col];
        int k = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr2[k] = arr[i][j];
                k++;
            }
        }
        System.out.println("The 2d array is");

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Printing the 1d array: ");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
        
    }
}
import java.util.*;

public class task_09 {
    public static void main(String[] args) {
        System.out.println("Please enter the size of the diag matrix: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); //   (3x3)  (4x4)
        int arr[] []= new int [n] [n]; //2d array er khetre at least row mention korte hbe

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr [i] [j]= sc.nextInt();
            }
        }
        Boolean flag = true; // Dhore nilam arr ekti identity matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    if (arr[i][j] != 1) {
                        flag = false;
                    }
                }
                if (i != j) {
                    if(arr[i][j] != 0){
                        flag = false;
                    }
                }
            }
        }
        if (flag) {
            System.out.println("This is a identity matrix");
        }
        else{
            System.out.println("This is not a identity matrix");
        }
    }
}

import java.util.*;

public class task_07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter the size of the array: ");
        int size = sc.nextInt();

        System.out.println("Please enter the elements of the array: ");
        double[] arr = new double[size];
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextDouble();
        }

        int count = 0;
        for (int i = 1; i < size; i++) {
            if (arr[i] == arr[i - 1]) {
                count++;
            } else {
                System.out.print(arr[i - 1] + " ");
            }
        }
        System.out.println(arr[size - 1]);
        System.out.println("Removed elements: " + count);
    }
}
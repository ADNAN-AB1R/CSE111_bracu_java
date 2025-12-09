import java.util.*;

public class task_06 {

    public static void main(String[] args) {
        //scanner anlam
        Scanner sc = new Scanner(System.in);

        //user ke bollam size dite
        System.out.println("Please enter the size of the array: ");
        //size input var er moddhe rakhlam
        int size = sc.nextInt();
        //size er soman arr create korlam
        int[] arr = new int[size];
        //user ke arr er elements input dite bollam
        System.out.println("Please enter the elements of the array: ");
        //loop er maddhome array input nilam
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        //koita ache gonar jonno count ana hoise        
        int[] count = new int[size];
        //count arr er prottek index a 0 bosano hoise
        for (int i = 0; i < size; i++) {
            count[i] = 0;
        }
        //main kaj.. Gonar kaj korte hbe
        for (int i = 0; i < size; i++) {
            int num = arr[i];
            boolean flag = false;
            for (int j = 0; j < i; j++) {
                if (arr[j] == num) {
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                for (int j = i; j < size; j++) {
                    if (arr[j] == num) {
                        count[i]++;
                    }
                }
            }
        }
        for (int i = 0; i < size; i++) {
            if (count[i] != 0) {
                System.out.println(arr[i] + " - " + count[i] + " times");
            }
        }
    }
}

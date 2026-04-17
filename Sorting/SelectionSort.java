import java.util.*;

public class SelectionSort {
    public static void main(String[] args) {

        int[] arr = { 30, 25, 21, 90, 20, 18, 27, 56, 10, 12, 8 };

        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            if(minIndex != i){
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }

        System.out.println("Sorted Array: "+ Arrays.toString(arr));
    }
}

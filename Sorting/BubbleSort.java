import java.util.*;

class BubbleSort {

    public static void main(String[] args) {

        int[] arr = { 9, 4, 2, 5, 7, 6, 3, 2, 1 };

        System.out.println("Original Array:" + Arrays.toString(arr) + "\n");

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        System.out.println("Sorted Array: "+ Arrays.toString(arr) +"\n");
    }
}
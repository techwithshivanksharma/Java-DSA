import java.util.*;


public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {6,10,2,5,7,9,8,0};

        for(int i=1; i<arr.length; i++){
            int key = arr[i];
            int j = i-1;
            while(j >= 0 && arr[j] > key){
                arr[j+1] = arr[j];
                j = j-1;
            }
            arr[j+1] = key;
        }

        System.out.println("Sorted Array: "+ Arrays.toString(arr));
    }
}

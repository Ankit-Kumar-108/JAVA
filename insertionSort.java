
import java.util.Arrays;

public class insertionSort {
    public static void main(String[] args) {
        int [] arr = {4, 3, 5, 2, 1};
        insertionSorting(arr);
    }

    static void insertionSorting(int[] arr) {
        for (int i = 0; i <= arr.length -2; i++) {
            for (int j = i+1; j > 0; j--) {
                if(arr[j] < arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
            }
        }
        System.out.println("Insertion Sort: "+ Arrays.toString(arr));
    }
}

import java.util.Arrays;
public class bubbleSort {
    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        bubbleSorting(arr);
    }

    static void bubbleSorting(int[] arr) {
        for(int i = 0; i < arr.length-1; i++) {
            boolean wasSorted = true;
            for(int j = 1; j < arr.length-i; j++) {
                if (arr[j] < arr[j-1]) {
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    wasSorted= false;
                }
            }
            if(wasSorted) {
                break;
            }
        }
        System.out.println("Sorted Array "+Arrays.toString(arr));
    }

}

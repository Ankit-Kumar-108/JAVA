
import java.util.Arrays;


public class selectionSort {
    public static void main(String[] args) {
        int[] arr = {4,5,2,3,1};
        selectionSorting(arr);
    }

    static void selectionSorting(int[] arr){
        for(int i = 0; i < arr.length-1 ; i++) {
             int maxIndex = 0;
             int last = arr.length-1-i;
            for(int j= 1; j <= last; j++){
                if(arr[maxIndex] < arr[j]) {
                    maxIndex = j;
                }
            }
            int temp = arr[last];
            arr[last] = arr[maxIndex];
            arr[maxIndex] = temp;
        }

        System.out.println("Selection Sort "+Arrays.toString(arr));
    }
}


import java.util.Arrays;

public class FindFirstAndLastPositionOfElementInSortedArray {

    public static void main(String[] args) {
        int arr[] = {1};
        int target = 1;
        int ans[] = {-1, -1};
        ans[0] = search(arr, target, true);
        ans[1] = search(arr, target, false);

        System.out.print(Arrays.toString(ans));
    }

    static int search(int arr[], int target, boolean isStartIndex) {
        if (arr.length == 0) {
            return -1;
        }
        int ans = -1;
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > target) {
                end = mid - 1;
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                ans = mid;
                if (isStartIndex) {
                    end = mid - 1;
                } else { 
                    start = mid + 1;
                }
            }
        }
        return ans;
    }

}

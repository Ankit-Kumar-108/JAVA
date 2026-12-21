
public class splitArrayLargestSum {

    public static void main(String[] args) {
        int[] nums = {1,4,4};
        int k = 3;
        System.out.println(
            arraySplitterAndSum(nums, k)
        );
    }

    static int arraySplitterAndSum(int[] arr, int target) {
        int max = 0;
        int total = 0;
        
        for(int i = 0; i <= arr.length-1; i++) {
            total += arr[i];
            if(max <= arr[i]) {
                max = arr[i];
            }
        }
        int start = max;
        int end = total;
        
        while (start < end) { 
            int sum = 0;
            int pieces = 1;
            int mid = start + (end- start)/2;
            for (int i = 0; i <= arr.length-1; i++) {
                if (sum + arr[i] <= mid) {
                    sum+= arr[i];
                } else {
                    sum = arr[i];
                    pieces++;
                }
            }
            if (pieces > target) {
                start = mid+1;
            } else {
                end = mid;
            }
        }
        return start;
    }
}

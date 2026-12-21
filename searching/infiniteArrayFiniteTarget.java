
public class infiniteArrayFiniteTarget {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 22, 33, 44, 55, 66, 77, 88, 99};
        int target =99;
        System.out.println(
                infiniteFinder(arr, target)
        );
    }

    static int infiniteFinder(int arr[], int target) {
        int start = 0;
        int end = 8;

        while (start <= end) {
            if (arr[end] >= target) {
                int end1 = end;
                int start1 = start;
                while (start1 <= end1) {
                    int mid = start1 + (end1 - start1) / 2;
                    if (arr[mid] > target) {
                        end1 = mid - 1;
                    } else if (arr[mid] < target) {
                        start1 = mid + 1;
                    } else {
                        return arr[mid];
                    }
                }
                return -1;
            } else {
                start = end + 1;
                end = end + end + 1;
            }
        }
        return -1;
    }
}

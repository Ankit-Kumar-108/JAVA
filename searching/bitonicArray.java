
public class bitonicArray {

    public static void main(String[] args) {
        int[] arr = {3, 5, 3, 2, 0};

        System.out.println(
                bitonicFinder(arr)
        );
    }

    static int bitonicFinder(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid + 1]) {   //arr = {0, 5, 4, 3, 2, 1, 0}
                if (arr[mid] > arr[mid - 1]) {
                    return arr[mid];
                } else {
                    end = mid - 1;
                }
            } else if (arr[mid] < arr[mid + 1]) {
                start = mid + 1;
            } else {
                return arr[mid];
            }
        }
        return -1;
    }
}

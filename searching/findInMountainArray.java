
public class findInMountainArray {

    public static void main(String[] args) {
        int[] mountainArr = {4,2,1};
        int target = 1;

        int index = bitonicArr(mountainArr, target);

        if (mountainArrLeft(mountainArr, target, index) < mountainArrRight(mountainArr, target, index)) {
            System.out.println(
                mountainArrLeft(mountainArr, target, index)
                );
            } else {
            System.out.println(
                mountainArrRight(mountainArr, target, index)
                );
        }
    

   

    }

    static int bitonicArr(int[] mountainArr, int target) {
        int start = 1;
        int end = mountainArr.length - 2;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mountainArr[mid] > mountainArr[mid + 1]) {
                if (mountainArr[mid] > mountainArr[mid - 1]) {
                    return mid;
                } else {
                    end = mid - 1;
                }
            } else if (mountainArr[mid] < mountainArr[mid + 1]) {
                start = mid + 1;
            } else {
                return mid;
            }

        }
        return -1;
    }

    static int mountainArrLeft(int[] arr, int target, int index) {
        int start = 0;
        int end = index;                 //{1, 5, 2}
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] >= target) {
                if (arr[mid] == target) {
                    return mid;
                } else {
                    end = mid - 1;
                }
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    static int mountainArrRight(int[] arr, int target, int index) {
        int start = index + 1;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start)/2;  //{4, 2, 1}
            if (arr[mid] <= target) {
                if (arr[mid] == target) {
                    return mid;
                } else {
                    end = mid -1;
                }
            } else if (arr[mid] > target) {
                start = mid +1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}

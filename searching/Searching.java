
public class Searching {

    public static void main(String[] args) {
        int arr[] = {2, 3, 5, 9, 14, 16, 18};
        int target = 15 ;

        System.out.println(
            "ceiling value "+
            ceilingValue(arr, target)
        );

        System.out.println(
            "floor value "+
            floorValue(arr, target)
        );
    }

    static int ceilingValue(int [] arr, int target) {
        if (arr.length == 0 || arr[arr.length -1]< target) {
            return -1;
        }
        int start = 0;
        int end = arr.length-1; //6

        while (start <= end) { 
            int mid = start + ( end - start)/2;
            if (arr[mid] == target){
                return arr[mid];
            } else if (arr[mid] < target) {
                start = mid +1;
            } else {
                end = mid -1;
            }
        }

        return arr[start];
    }

    static int floorValue(int [] arr, int target) {
        if (arr.length == 0 || arr[arr.length-1] < target) {
            return -1;
        }

        int start = 0;
        int end = arr.length-1;

        while (start <= end) { 
            int mid = start + (end-start) /2;
            // System.out.println(mid);
            if (arr[mid] == target) {
                return arr[mid];
            } else if( arr[mid] < target) {
                start = mid+1 ;
            } else {
                end = mid-1;
            }
        }

        return arr[end];
    }
}

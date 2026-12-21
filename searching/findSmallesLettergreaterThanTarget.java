public class findSmallesLettergreaterThanTarget {
    public static void main(String[] args) {
        char arr[] = {'c', 'f', 'j'};
        char target = 'j';

        System.out.println(
            greatestLetter(arr, target)
        );
    }

    static char greatestLetter(char arr[], char target) {
        if(arr[arr.length-1] < target || arr[arr.length-1] == target ) {
            return arr[0] ;
        }
        int start = 0;
        int end = arr.length-1;

        while (start <= end) { 
            int mid = start + (end -start)/2;
            if (arr[mid] > target) {
                end =  mid-1;
            } else {
                start = mid+1;
            }
        }
        return arr[start];
    }
}

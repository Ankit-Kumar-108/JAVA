
public class specialPositonInMatrix {

    public static void main(String[] args) {
        int[][] arr = {
            {1, 0, 0},
            {0, 0, 1},
            {1, 0, 0}
        };

        System.out.println(
                searchPosition(arr)
        );
    }

    static int searchPosition(int[][] arr) {

        int count = 0;
        boolean counted1 = false;
        boolean counted2 = false;
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr.length; col++) {
                if (arr[row][col] == 1) {
                    int c = 0;
                    int r = 0;
                    for (r = 0; r < arr.length; r++) {
                        if (r != row && arr[r][col] == 1) {
                            counted1 = false;
                            break;
                        } else {
                            counted1 = true;
                        }
                    }
                    for (c = 0; c < arr.length; c++) {
                        if (c != col && arr[row][c] == 1) {
                            counted2 = false;
                            break;
                        } else {
                            counted2 = true;
                        }
                    }
                    if(counted1 && counted2) {
                        count++;
                    }
                }

            }
        }
        return count;
    }
}

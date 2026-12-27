


// Searching - Question no. 2;


import java.util.Arrays;


public class SearchInRange {
    public static void main(String[] args) {
        int[] arr = {18, 12, -7, 3, 14, 28};
        int target = 3;  // if I search for something outside this range it will give me -1;
        System.out.println(range(arr, target, 1, 4));

    }


    static int range(int[] arr, int target, int start, int end) {
        if (arr.length == 0) {
            return -1;
        }

        // run a for loop
        for (int index = start; index <= end; index++) {
            int element = arr[index];
            if (element == target) {
                return index;
            }
        }

        return -1;
    }
}

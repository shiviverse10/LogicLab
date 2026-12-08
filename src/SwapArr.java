

import java.util.Arrays;

public class SwapArr {
    public static void main(String[] args) {




        // Q :- Swap numbers in arrays ??
//        int[] arr = new int[5];
          // or

        int[] arr = {1, 3, 54, 23, 10};
        swap(arr, 1, 3);
        System.out.println(Arrays.toString(arr));

    }


    static void swap(int[] arr, int index1, int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
}

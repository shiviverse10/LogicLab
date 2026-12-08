

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {




        // Q :- Reverse in arrays ??
        // This code work for both odd and even number of arrays :)
//        int[] arr = new int[5];
        // or

        int[] arr = {1, 3, 54, 23, 10};
//        swap(arr, 1, 3);
        reverse(arr);
        System.out.println(Arrays.toString(arr));

    }

    static void reverse(int[] arr){
        int start = 0;
        int end = arr.length-1;

        while(start < end){
            //swap
            swap(arr, start, end);
            start++;
            end--;
        }

    }
    static void swap(int[] arr, int index1, int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
}

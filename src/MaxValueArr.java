
// Q :- Find out the maximum value in array and in range also ?????


import java.util.Arrays;

public class MaxValueArr {
    public static void main(String[] args) {

        int[] arr = {24, 35, 65, 10, 40};
        System.out.println(max(arr));
        System.out.println(maxRange(arr, 3, 4));
    }

    // Imagine that arr is not empty
    static int max(int[] arr){
        // Let's say arr is empty , so the edge case is :

        if( arr.length == 0){
           return -1;
        }

        int maxVal = arr[0];   // If it is empty(arr) , so you can use Integer.MIN_VALUE;    So, you can take random value basically and compare that with :)
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > maxVal){
                maxVal = arr[i];
            }
        }
        return maxVal;
    }

    static int maxRange(int[] arr, int start, int end){

        // Work on edge cases here, like when array is empty or being null or whatever >>

        if(end > start ){
            return -1;
        }

        if(arr == null){
            return -1;
        }
        int maxVal = arr[start];   // If it is empty(arr) , so you can use Integer.MIN_VALUE;    So, you can take random value basically and compare that with :)
        for (int i = start; i <= end; i++) {
            if(arr[i] > maxVal){
                maxVal = arr[i];
            }
        }
        return maxVal;

    }
}

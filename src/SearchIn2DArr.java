//
//
//import java.util.Arrays;
//
//
//public class SearchIn2DArr {
//    public static void main(String[] args) {
//        int[][] arr = {
//                {23,4,1},
//                {18,12,3,9},
//                {78,99,34,56},
//                {18,12}
//        };
//        int target = 56;
//        int[] ans = search(arr, target); // format of return value {row, col}
//        System.out.println(Arrays.toString(ans));
//    }
//    static int[] search(int[][] arr, int target){
//        for(int row = 0; row < arr.length; row++) {
//            for(int col = 0; col < arr[row].length; col++){
//                if(arr[row][col] == target){
//                    return new int[]{row, col};      // You are initializing an array and where is it declared .... so, that's here we will create a new object using (new) keyword.
//                }
//            }
//
//        }
//        return new int[]{-1,-1};
//    }
//}











// similarly You can also find maximum in 2D Array :)

import java.util.Arrays;


public class SearchIn2DArr {
    public static void main(String[] args) {
        int[][] arr = {
                {23,4,1},
                {18,12,3,9},
                {78,99,34,56},
                {18,12}
        };
        int target = 56;
        int ans = max(arr);
        System.out.println(ans);
    }
    static int max(int[][] arr){
        int max = Integer.MIN_VALUE; // Basically integer is a class and it contains a minimum value
        for(int row = 0; row < arr.length; row++) {
            for(int col = 0; col < arr[row].length; col++){
                if(arr[row][col] > max){
                    max = arr[row][col];      // You are initializing an array and where is it declared .... so, that's here we will create a new object using (new) keyword.
                }
            }

        }
        return max;
    }
}


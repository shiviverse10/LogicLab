
// Two Sum problem in DSA - Different ways to solve two sum


// Approach 1 - Brute force ( Nested loops and pair formation)

//import java.util.Arrays;
//import java.util.Scanner;
//
//
//public class TwoSumArr {
//    public static void main(String[] args) {
//
//        int[] nums = {3, 2, 4, 8};
//        int target = 6;
//
//        for (int i = 0; i < nums.length; i++) {
//            for(int j = i+1;j< nums.length; j++){
//
//                if(nums[i] + nums[j] == target){
//                    System.out.println(Arrays.toString(new int[]{i, j}));
//                    return;
//
//                }
//
//        }
//
//    }
// }
//}



// Brute force approach using functions :)


import java.util.Arrays;

public class TwoSumArr{
    public static void main(String[] args) {
        int[] arr = {2,11,7,15};
        int target = 9;

        int[] ans = Sum(arr, target);
        System.out.println(Arrays.toString(ans));

    }

    static int[] Sum(int[] arr, int target){
        for (int i = 0; i < arr.length; i++) {
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] + arr[j] == target){
                    return new int[]{i,j};
                }
            }

        }
        return new int[]{};
    }

}

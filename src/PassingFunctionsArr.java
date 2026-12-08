

import java.util.Arrays;
import java.util.Scanner;


public class PassingFunctionsArr {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int[] nums = {3, 4, 5, 10, 12};
        System.out.println(Arrays.toString(nums));
        change(nums);
        System.out.println(Arrays.toString(nums));


    }

    static void change(int[] arr){
        arr[1] = 34;
    }
}

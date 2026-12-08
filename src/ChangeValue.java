

// If both reference variable point towards the same value so how original value should be change let's look at this thing >> In methods

import java.util.Arrays;

public class ChangeValue {
    public static void main(String[] args) {

        // create an array - example for how to change original value
      int[] arr = {1, 3, 55, 43, 6};
      change(arr);
        System.out.println(Arrays.toString(arr));
    }



    static void change(int[] nums){
        nums[0] = 99;              // If you make a change to the object via this reference variable, same object will be changed
    }
}

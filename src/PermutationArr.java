
import java.util.Arrays;

public class PermutationofArr {
    public static void main(String[] args){

        int[] nums = {0,2,1,3,4,5};
        int[] ans = new int[nums.length];
        for(int i = 0; i <nums.length; i++){
            ans[i] = nums[nums[i]];
        }
        System.out.println(Arrays.toString(ans));
    }
}

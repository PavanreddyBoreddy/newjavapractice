package array.array_assignments;

import java.util.Arrays;

public class array3 {
    public static void main(String[] args) {
         int[] nums = {1, 2, 3, 4};
        int[] result = runningSum(nums); // ✅ now valid
        System.out.println(Arrays.toString(result));
    }
       public static int[] runningSum(int[] nums) { // ✅ made static
        int[] result = new int[nums.length];
        result[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            result[i] = result[i - 1] + nums[i];
        }
        return result;
    }

}

import java.util.*;

public class Main {

    public static int maxSubArray(int[] nums) {

        int current_sum = 0;
        int max = 0;

        for (int i=0;i<nums.length;i++)
        {
            current_sum =Math.max(nums[i], current_sum+nums[i]);

            max = Math.max(max, current_sum);

        }

        return max;
    }

    public static void main(String[] args) {

        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int result = maxSubArray(nums);

        System.out.println("Maximum subarray sum: " + result);
    }
}
import java.util.*;

public class Main {

    public static int maxSubarraySumCircular(int[] nums) {

        int totalsum = 0;

        int current_max = 0;
        int max = nums[0];

        int current_min = 0;
        int min = nums[0];

        for(int num : nums)
        {
            current_max = Math.max(num, current_max+num);
            max = Math.max(max,current_max);

            current_min =Math.min(num, current_min+num);
            min = Math.min(min,current_min);

            totalsum+=num;

        }

        if(max<0)
        {
            return max;
        }
        return Math.max(max, totalsum-min);
    }

    public static void main(String[] args) {

        int[] nums = {5, -3, 5};

        int result = maxSubarraySumCircular(nums);

        System.out.println("Maximum circular subarray sum: " + result);
    }
}
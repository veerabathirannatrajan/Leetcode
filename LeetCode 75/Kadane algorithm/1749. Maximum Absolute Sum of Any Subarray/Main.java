import java.util.*;

public class Main {

    public static int maxAbsoluteSum(int[] nums) {

        int tot_max = 0;

        int current_max = 0;
        int max_sum = nums[0];

        int current_min = 0;
        int min_sum = nums[0];



        for(int num : nums)
        {
            current_max=Math.max(num, current_max+num);
            max_sum= Math.max(max_sum, current_max);

            current_min = Math.min(num, current_min+num);
            min_sum = Math.min(current_min, min_sum);

        }

        if(max_sum<0)
            max_sum *=-1;
        System.out.println(max_sum);
        if (min_sum<0) {
            min_sum*=-1;

            System.out.println(min_sum);
        }

        tot_max = Math.max(max_sum, min_sum);

        return tot_max;
    }

    public static void main(String[] args) {

        int[] nums = {1, -3, 2, 3, -4};

        int result = maxAbsoluteSum(nums);

        System.out.println("Maximum absolute subarray sum: " + result);
    }
}
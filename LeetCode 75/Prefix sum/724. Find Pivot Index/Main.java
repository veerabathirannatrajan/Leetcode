import java.util.*;

public class Main {

    public static int pivotIndex(int[] nums) {

        int left_sum = 0;
        int total_sum = 0;

        for (int num : nums)
        {
            total_sum+=num;
        }

        for (int i=0;i<nums.length;i++)
        {
            int right_sum = total_sum - left_sum -nums[i];

            if(left_sum == right_sum)
                return i;

            left_sum+=nums[i];
        }


        

        return -1;
    }

    public static void main(String[] args) {

        int[] nums = {1, 7, 3, 6, 5, 6};

        int result = pivotIndex(nums);

        System.out.println("Pivot index: " + result);
    }
}
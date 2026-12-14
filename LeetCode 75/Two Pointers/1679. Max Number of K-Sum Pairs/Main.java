import java.util.*;

public class Main {

    public static int maxOperations(int[] nums, int k) {

        int left = 0 ;
        int right = nums.length-1;
        int count = 0;
        

        Arrays.sort(nums);

        while (left<right) 
        {
            int sum = nums[left] + nums[right];

            if(sum == k)
            {
                count++;
                left++;
                right--;

            }
  
            else if(sum<k)
            {
                left++;
            }

            else
            {
                right--;
            }
        }

        System.out.println(count);

        return count;
    }

    public static void main(String[] args) {

        int[] nums = {3,1,3,4,3};
        int k = 6;

        int result = maxOperations(nums, k);

        System.out.println("Maximum operations: " + result);
    }
}
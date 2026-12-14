import java.util.*;

public class Main {

    public static double findMaxAverage(int[] nums, int k) {

        double sum = 0;
        
        for(int i = 0 ; i < k ; i++)
        {
            sum += nums[i];
        }

        double  max = sum / k;
        double avg = 0;
        

        for(int i = k ; i < nums.length ; i++)
        {
            sum = sum - nums[i-k] + nums[i];
            avg = sum/avg;


            max = Math.max(avg, max);

            

        }

        return max;
    }

    public static void main(String[] args) {

        int[] nums = {1, 12, -5, -6, 50, 3};
        int k = 4;

        double result = findMaxAverage(nums, k);

        System.out.println("Maximum average: " + result);
    }
}
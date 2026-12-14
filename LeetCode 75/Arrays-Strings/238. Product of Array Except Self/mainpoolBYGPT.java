import java.util.*;

public class mainpoolBYGPT {
    public static int[] productExceptSelf(int[] nums) {

        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];
        int[] result = new int[nums.length];
        Arrays.fill(result, 1);
        Arrays.fill(prefix, 1);
        Arrays.fill(suffix, 1);

        int p = 1;
        for(int i = 0 ; i < nums.length ; i++)
        {
            prefix[i] = p;
            p *= nums[i];
        }

        int s = 1;
        for(int i = nums.length-1 ; i>=0 ; i--)
        {
            suffix[i] = s;
            s *= nums[i];
        }

        for(int i = 0 ; i<nums.length ; i++)
        {
            result[i] = prefix[i]*suffix[i];
        }

        

        System.out.println(Arrays.toString(prefix));
        System.out.println(Arrays.toString(suffix));
        return result;
    }

    public static void main(String[] args) {

        int[] nums =   {2, 3, 4, 5};

        int[] result = productExceptSelf(nums);

        System.out.println(Arrays.toString(result));
    }
}

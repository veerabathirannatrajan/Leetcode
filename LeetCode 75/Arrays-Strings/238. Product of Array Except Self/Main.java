
import java.util.*;

public class Main {

    public static int[] productExceptSelf(int[] nums) {

        int[] res = new int[nums.length];
        Arrays.fill(res, 1);
        int p=0;

        for(int i = 0 ; i < nums.length ; i++)
        {
            while(p<nums.length)
            {
                if(p == i && p != nums.length-1)
                {
                    p++;
                }
                res[i] = res[i] * nums[p];
                p++;
            }


            p=0;
        }
        res[nums.length-1] = 1;
        for(int i = nums.length-2 ; i>=0 ; i--)
        {
            res[nums.length-1] *= nums[i];
        }

        


        return res;
    }

    public static void main(String[] args) {

        int[] nums =   {1, 2, 3, 4, 5, 6, 7, 8};

        int[] result = productExceptSelf(nums);

        System.out.println(Arrays.toString(result));
    }
}

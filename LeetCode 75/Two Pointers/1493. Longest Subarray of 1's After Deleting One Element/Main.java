public class Main {


    public static int longestSubarray(int[] nums) {

        int count = 0 ;
        int maxlen = 0;
        int left = 0;

        for(int right = 0 ; right < nums.length ; right++)
        {
            if(nums[right]==0)
                count++;

            while (count > 1) {

                if(nums[left]== 0)
                    count--;
                left++;
                
            }

            maxlen = Math.max(maxlen, right-left);
        }

        return maxlen;

    }

    public static void main(String[] args) {

        int[] nums = {1, 1, 0, 1};

        int result = longestSubarray(nums);

        System.out.println("Result: " + result);
    }
}
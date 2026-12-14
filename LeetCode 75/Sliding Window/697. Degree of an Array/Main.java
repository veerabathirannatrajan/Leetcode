import java.util.*;

public class Main {

    public static int findShortestSubArray(int[] nums) {

        HashMap<Integer,Integer> frequency = new HashMap<>();
        HashMap<Integer, Integer> firstIndex = new HashMap<>();
        HashMap<Integer, Integer> lastIndex = new HashMap<>();

        for(int i = 0;i<nums.length ; i++)
        {
            frequency.put(nums[i], frequency.getOrDefault(nums[i], 0)+1);
            firstIndex.putIfAbsent(nums[i], i);
            lastIndex.put(nums[i], i);
        }
        int degree = Collections.max(frequency.values());
        int minlen = nums.length;

        for(int num : frequency.keySet())
        {
            if(frequency.get(num)==degree)
            {
                int len = lastIndex.get(num) - firstIndex.get(num)+1;
                minlen = Math.min(minlen, len);
            }
        }

        return minlen;

    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 2, 3, 1};

        int result = findShortestSubArray(nums);

        System.out.println("Shortest subarray length: " + result);
    }
}
import java.util.*;

public class Main {

    public static List<List<Integer>> findDifference(int[] nums1, int[] nums2) {

        HashSet<Integer> n1 = new HashSet<>();
        HashSet<Integer> n2 = new HashSet<>();
        

        for (int num : nums1) {
            n1.add(num);
        }

        for (int num : nums2) {
            n2.add(num);
        }

        List<List<Integer>> res = new ArrayList<>();

        res.add(new ArrayList<>());
        res.add(new ArrayList<>());

        for(int num :n1)
        {
            if(!n2.contains(num))
                res.get(0).add(num);
        }

        for(int num :n2)
        {
            if(!n1.contains(num))
                res.get(1).add(num);                
            
        }

        return res;
    }

    public static void main(String[] args) {

        int[] nums1 = {1,2,3,3};
        int[] nums2 = {1,1,2,2};

        List<List<Integer>> result = findDifference(nums1, nums2);

        System.out.println(result);
    }
}
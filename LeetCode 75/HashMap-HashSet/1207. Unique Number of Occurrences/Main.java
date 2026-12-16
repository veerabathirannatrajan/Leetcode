import java.util.*;

public class Main {

    public static boolean uniqueOccurrences(int[] arr) {

        HashMap<Integer,Integer> freq = new HashMap<>();
        HashSet<Integer> res = new HashSet<>();

        for(int num : arr)
        {
            freq.put(num, freq.getOrDefault(num, 0)+1);
        }

        for(int num:freq.values())
        {
            if(res.contains(num))
                return false;

            res.add(num);
        }

        return true;
    }

    public static void main(String[] args) {

        int[] arr = {-3,0,1,-3,1,1,1,-3,10,0};

        boolean result = uniqueOccurrences(arr);

        System.out.println("Unique occurrences: " + result);
    }
}
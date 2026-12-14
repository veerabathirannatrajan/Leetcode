
import java.util.*;

public class Main {

    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {

        ArrayList<Boolean> arr = new ArrayList<>();
        int max =  Arrays.stream(candies).max().getAsInt();

        for (int i = 0 ; i < candies.length; i++)
        {
            if((candies[i] + extraCandies) >= max )
            {
                arr.add(true);
            }

            else
                arr.add(false);
            
            }


        return arr;
    }

    public static void main(String[] args) {

        int[] candies = {2,3,5,1,3};
        int extraCandies = 3;

        List<Boolean> result = kidsWithCandies(candies, extraCandies);

        System.out.println(result);
    }
}

import java.util.*;

public class Main {

    public static int largestAltitude(int[] gain) {
        int current = 0;
        int max = 0 ;
        for(int i = 0 ; i < gain.length ; i++)
        {
            current+=gain[i];
            max= Math.max(max,current);
        }


       

        return max;
    }

    public static void main(String[] args) {

        int[] gain = {52,-91,72};

        int result = largestAltitude(gain);

        System.out.println("Highest altitude: " + result);
    }
}
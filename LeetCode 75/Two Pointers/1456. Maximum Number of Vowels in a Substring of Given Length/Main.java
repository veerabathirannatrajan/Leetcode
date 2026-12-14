import java.util.*;

public class Main {

    public static int maxVowels(String s, int k) {


        int count = 0;
        for (int i = 0 ;  i< k;i++)
        {
            if("AEIOUaeiou".indexOf(s.charAt(i))!=-1)
            {
                count++;
            }
        }

        int max = count;
                    System.out.println(max);



        for(int i = k ; i<s.length() ; i++)
        {
            if("AEIOUaeiou".indexOf(s.charAt(i-k))!=-1)
                count--;
            if("AEIOUaeiou".indexOf(s.charAt(i))!=-1)
                count++;

            max =  Math.max(max, count);
            System.out.println(max);
        }

        return max;
    }

    public static void main(String[] args) {

        String s = "tryhard";
        int k = 4;

        int result = maxVowels(s, k);

        System.out.println("Maximum vowels: " + result);
    }
}
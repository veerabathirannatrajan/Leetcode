import java.util.*;

public class Main {

    public static boolean closeStrings(String word1, String word2) {

        HashMap<Character,Integer> w1 = new HashMap<>();
        HashMap<Character,Integer> w2 = new HashMap<>();
        HashMap<Integer,Integer> f1 = new HashMap<>();
        HashMap<Integer,Integer> f2 = new HashMap<>();

        HashSet<Integer> res = new HashSet<>();

        for(char i : word1.toCharArray())
            w1.put(i, w1.getOrDefault(i, 0)+1);

        for(char i : word2.toCharArray())
            w2.put(i, w2.getOrDefault(i, 0)+1);

        System.out.println(w1);
        System.out.println(w2);


        if(!(w1.keySet().equals(w2.keySet())))
        {
            return false;            
        }

        for(int i : w1.values())
            f1.put(i, f1.getOrDefault(i, 0)+1);

        for(int i : w2.values())
            f2.put(i, f2.getOrDefault(i, 0)+1);
        System.out.println(f1);
        System.out.println(f2);


        if(!f1.equals(f2))
            return false;


        System.out.println("all pass");


        return true;
    }

    public static void main(String[] args) {

        String word1 = "cabbba";
        String word2 = "abbccc";

        boolean result = closeStrings(word1, word2);

        System.out.println("Are close strings: " + result);
    }
}
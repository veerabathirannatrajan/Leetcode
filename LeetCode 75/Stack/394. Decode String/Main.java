import java.util.*;

public class Main {

    public static String decodeString(String s) {

        Deque<Integer> count = new ArrayDeque<>();
        Deque<StringBuilder> string = new ArrayDeque<>();

        StringBuilder current  =  new StringBuilder();

        int num = 0 ; 


        for(char c : s.toCharArray())
        {
            if( Character.isDigit(c))
                num = num * 10 + (c - '0');

            else if (c == '[')
            {
                count.push(num);
                string.push(current);
                num = 0;
                current = new StringBuilder();
            }

            else if (c == ']') 
            {
                int times = count.pop();
                StringBuilder prev = string.pop();

                for(int i = 0 ; i < times ; i++)
                {
                    prev.append(current);
                }

                current = prev;
                
            }

            else
                current.append(c);


        }

        return current.toString();
    }

    public static void main(String[] args) {

        String s = "3[a2[c]]";

        String result = decodeString(s);

        System.out.println("Result: " + result);
    }
}
import java.util.*;

public class Main {

    public static String removeStars(String s) {

        StringBuilder sb = new StringBuilder();

        Deque<Character> stack = new ArrayDeque<>();

        for(char c : s.toCharArray())
        {
            if(c != '*')
                stack.push(c); 
            else if(!stack.isEmpty())  
                stack.pop();    
        }

        System.out.println(stack);

        for(char c : stack)
            sb.append(c);

        // System.out.println(sb.reverse().toString());

        return sb.toString();
    }

    public static void main(String[] args) {

        String s = "poolfn**ff**";// "lecoe"

        String result = removeStars(s);

        System.out.println("Result: " + result);
    }
}
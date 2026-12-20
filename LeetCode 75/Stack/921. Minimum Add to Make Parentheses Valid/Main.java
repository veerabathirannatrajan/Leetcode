import java.util.*;

public class Main {

    public static int minAddToMakeValid(String s) {

        Deque<Character> stack = new ArrayDeque<>();

        int count = 0;

        for(char c : s.toCharArray())
        {
            if(c == '(')
                stack.push(c);

            else
            {
                

                if(!stack.isEmpty() && c == ')' && stack.peek() == '(')
                    stack.pop();
                else 
                    stack.push(c);
            }
        }

        return stack.size();
    }

    public static void main(String[] args) {

        String s = "((())";

        int result = minAddToMakeValid(s);

        System.out.println("Minimum additions: " + result);
    }
}
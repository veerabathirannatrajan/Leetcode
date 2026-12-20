import java.util.*;

public class Main {

    public static String removeOuterParentheses(String s) {

        StringBuilder sb = new StringBuilder();

        int depth = 0;


        for (int i = 0; i < s.length(); i++) {

        if (s.charAt(i) == '(')
        {

            if (depth > 0) {
                sb.append(s.charAt(i));
            }

            depth++;
        }

        else {

            if (depth > 1) {
                sb.append(s.charAt(i));
            }

        depth--;
    }
}

        return sb.toString();
    }

    public static void main(String[] args) {

        String s = "(()())(())(()(()))";

        //String s = "(()())     (())     (()(()))";
        //           "(()())" + "(())" + "(()(()))";
        //           " ()() " + " ()"  + " ()(()) " = "()()()()(())"''

        String result = removeOuterParentheses(s);

        System.out.println("Result: " + result);
    }
}
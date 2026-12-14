
import java.util.*;

public class Main {

    public static String reverseWords(String s) {

        String[] arr = s.trim().split("\\s+");

        String res = "";

        

        StringBuilder sb = new StringBuilder(res);

        for(int i=arr.length-1 ; i >=0 ; i--)
        {
            sb.append(arr[i]);
            if(i != 0)
            {sb.append(" ");}
        }


        return sb.toString();
    }

    public static void main(String[] args) {

        String s ="a good   example";

        String result = reverseWords(s);

        System.out.println(result);
    }
}

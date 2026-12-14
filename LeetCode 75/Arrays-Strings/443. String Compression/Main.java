
import java.util.*;

public class Main {

    public static int compress(char[] chars) {

        int i = 0;
        int write = 0;

        while (i < chars.length) 
        {
            char current = chars[i];
            int count = 0;

            while(i < chars.length && chars[i] == current)
            {
                i++;
                count++;
            }

            chars[write] = current;
            write++;

            if(count > 1)
            {
                char[] digits = String.valueOf(count).toCharArray();

                for (char digit : digits) {
                    chars[write] = digit;
                    write++;
}
            }
        }

        System.out.println(chars);
        return write;
    }

    public static void main(String[] args) {

        char[] chars = {'a', 'a', 'b', 'b', 'c', 'c', 'c'};

        int newLength = compress(chars);

        System.out.println("New length: " + newLength);

        System.out.println("Compressed array: "
                + Arrays.toString(Arrays.copyOf(chars, newLength)));
    }
}

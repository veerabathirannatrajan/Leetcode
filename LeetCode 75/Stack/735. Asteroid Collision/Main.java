import java.util.*;

public class Main {

    public static int[] asteroidCollision(int[] asteroids) {

        Deque<Integer> stack = new ArrayDeque<>();


       for (int i : asteroids) 
        {

            boolean alive = true;

            if (i > 0) {
                stack.push(i);
            }

            else {

                while (alive && !stack.isEmpty() && stack.peek() > 0) {

                    if (stack.peek() < Math.abs(i)) {
                        stack.pop();
                    }
                    else if (stack.peek() == Math.abs(i)) {
                        stack.pop();
                        alive =false;
                    }
                    else {
                        alive = false;
                    }
                }

                if (alive) {
                    stack.push(i);
                }
    }
}

        System.out.println(stack);

        int[] result = new int[stack.size()];

        for (int i = 0; i < result.length; i++) {
            result[i] = stack.pollLast();
        }

        return result;
    }

    public static void main(String[] args) {

        int[] asteroids = {3,5,-6,2,-1,4};

        int[] result = asteroidCollision(asteroids);

        System.out.println("Result: " + Arrays.toString(result));
    }
}
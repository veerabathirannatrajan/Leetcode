import java.util.*;

class RecentCounter {

    Deque<Integer> queue;

    public RecentCounter() {

        queue =new ArrayDeque<>();

    }

    public int ping(int t) {

        queue.offer(t);

        

        while(!queue.isEmpty() && queue.peek() < t-3000)
        {

            queue.poll();
        }


        return queue.size();
    }

    public static void main(String[] args) {

        RecentCounter obj = new RecentCounter();

        System.out.println(obj.ping(1));     // 1
        System.out.println(obj.ping(100));   // 2
        System.out.println(obj.ping(3001));  // 3
        System.out.println(obj.ping(3002));  // 3
    }
}
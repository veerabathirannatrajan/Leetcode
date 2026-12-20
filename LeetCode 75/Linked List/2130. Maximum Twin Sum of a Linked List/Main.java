import java.util.*;

public class Main {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static int pairSum(ListNode head) {

        
        ListNode slow = head;
        ListNode fast = head;

        while (fast!=null && fast.next != null) 
        {
            slow =slow.next;
            fast = fast.next.next;                        
        }
        
        ListNode prev =null;
        ListNode curr = slow;

        while(curr != null )
        {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr =next;
        }
        int max = 0;
        int pool = 0;

        while (head != null && prev != null)
        {
            max = Math.max(max , head.val + prev.val);
            head = head.next;
            prev = prev.next;          

        }

        return max;
    }

    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);

            if (head.next != null)
                System.out.print(" -> ");

            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // Enter your linked list here
        int[] arr = {47,22,81,46,94,95,90,22,55,91,6,83,49,65,10,32,41,26,83,99,14,85,42,99,89,69,30,92,32,74,9,81,5,9};

        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }

        ListNode head = dummy.next;

        System.out.print("Linked List: ");
        printList(head);

        int result = pairSum(head);

        System.out.println("Maximum Twin Sum: " + result);
    }
}
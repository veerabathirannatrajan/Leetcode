import java.util.*;

public class Main {

    static class ListNode {
        int val;
        ListNode next;

        ListNode() {}

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public static ListNode deleteMiddle(ListNode head) {


        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        ListNode curr = dummy;

        ListNode slow = curr;
        ListNode fast = head;

        if (head == null || head.next == null)
            return null;

        while (fast!=null && fast.next !=null) {

            slow = slow.next;
            fast = fast.next.next;
            
            
        }

        slow.next = slow.next.next;

        return  dummy.next;
    }

    public static void main(String[] args) {

        // Create linked list: 1 -> 3 -> 4 -> 7 -> 1 -> 2 -> 6

        ListNode head = new ListNode(1);
        head.next = new ListNode(3);
        // head.next.next = new ListNode(4);
        // head.next.next.next = new ListNode(7);
        // head.next.next.next.next = new ListNode(1);
        // head.next.next.next.next.next = new ListNode(2);
        // head.next.next.next.next.next.next = new ListNode(6);

        System.out.print("Original List: ");
        printList(head);

        head = deleteMiddle(head);

        System.out.print("After Deletion: ");
        printList(head);
    }

    public static void printList(ListNode head) {

        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }

        System.out.println();
    }
}
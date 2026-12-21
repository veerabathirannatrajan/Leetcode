import java.util.*;

public class Main {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean hasPathSum(TreeNode root, int targetSum) {

        if (root == null)
            return false;

        int rem = targetSum - root.val;

        if (root.left == null && root.right == null)
            return rem == 0;

        return hasPathSum(root.left, rem) ||
               hasPathSum(root.right, rem);
    }

    public static TreeNode buildTree(Integer[] arr) {

        if (arr.length == 0 || arr[0] == null)
            return null;

        TreeNode root = new TreeNode(arr[0]);

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {

            TreeNode current = queue.poll();

            if (i < arr.length && arr[i] != null) {
                current.left = new TreeNode(arr[i]);
                queue.offer(current.left);
            }
            i++;

            if (i < arr.length && arr[i] != null) {
                current.right = new TreeNode(arr[i]);
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    public static void main(String[] args) {

        Integer[] arr = {
            5, 4, 8, 11, null, 13, 4,
            7, 2, null, null, null, 1
        };

        int targetSum = 22;

        TreeNode root = buildTree(arr);

        boolean result = hasPathSum(root, targetSum);

        System.out.println(result);
    }
}
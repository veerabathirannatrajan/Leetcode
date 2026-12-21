import java.util.*;

public class Main {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean leafSimilar(TreeNode root1, TreeNode root2) {

        ArrayList<Integer> arr1 =new ArrayList<>();
        ArrayList<Integer> arr2 =new ArrayList<>();

        collectLeaves(root1, arr1);
        collectLeaves(root2, arr2);
        
        return arr1.equals(arr2);
    }

    public static void collectLeaves(TreeNode root, List<Integer> leaves) {

        if(root == null)
            return;
        if(root.right == null && root.left == null)
            leaves.add(root.val);
        
        collectLeaves(root.left, leaves);
        collectLeaves(root.right, leaves);

    }

    // Build binary tree from level-order input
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

        // Enter Tree 1
        Integer[] arr1 = {3,5,1,6,2,9,8,null,null,7,4};

        // Enter Tree 2
        Integer[] arr2 = {3,5,1,6,7,4,2,null,null,null,null,null,null,9,8};

        TreeNode root1 = buildTree(arr1);
        TreeNode root2 = buildTree(arr2);

        boolean result = leafSimilar(root1, root2);

        System.out.println("Are Leaf Similar? " + result);
    }
}
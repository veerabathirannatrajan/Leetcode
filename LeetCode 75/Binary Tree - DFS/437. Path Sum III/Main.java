import java.util.*;

public class Main {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }


    public static int pathSum(TreeNode root, int targetSum) {

        if (root == null)
            return 0;


        

        return countFromNode(root, targetSum) + pathSum(root.left, targetSum) + pathSum(root.right, targetSum);
    }

    // Count paths starting from the current node
    public static int countFromNode(TreeNode root, long targetSum) {

        if(root == null)
        {
            return 0;
        }

        int count = 0;

        if (root.val == targetSum)
        {
            count ++;
        }
        
        long rem = targetSum - root.val;

        count += countFromNode(root.left, rem);
        count += countFromNode(root.right, rem);

        return count;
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
            5,4,8,11,null,13,1,7,2,null,null,5,null
        };

        int targetSum = 22;

        TreeNode root = buildTree(arr);

        int result = pathSum(root, targetSum);

        System.out.println("Number of paths: " + result);
    }
}
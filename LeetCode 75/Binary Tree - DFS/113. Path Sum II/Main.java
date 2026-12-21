import java.util.*;

public class Main {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static List<List<Integer>> pathSum(TreeNode root, int targetSum) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        dfs(root, targetSum, path, result);


        return result;
    }

    public static void dfs(TreeNode root, int targetSum, List<Integer> path, List<List<Integer>> result) 
    {

        if(root == null)
        {
            return;
        }

        path.add(root.val);

        int rem = targetSum - root.val;

        if(root.right == null && root.left == null && rem == 0)
        {
            result.add(new ArrayList<>(path));            
        }

        dfs(root.left, rem, path, result);
        dfs(root.right, rem, path, result);

        path.remove(path.size() - 1);
       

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
            7, 2, null, null, 5, 1
        };

        int targetSum = 22;

        TreeNode root = buildTree(arr);

        List<List<Integer>> result = pathSum(root, targetSum);

        System.out.println(result);
    }
}
package common;

import java.util.Queue;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

// Definition for a binary tree node.
public class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode() {
    }

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    // Level-order (breadth-first)
    public static TreeNode fromArray(Integer... values) {
        if (values == null || values.length == 0 || values[0] == null) {
            return null;
        }

        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;

        while (!queue.isEmpty() && i < values.length) {
            TreeNode current = queue.poll();

            // Attach the left child
            if (values[i] != null) {
                current.left = new TreeNode(values[i]);
                queue.offer(current.left);
            }
            i++;

            // Attach the right child
            if (i < values.length && values[i] != null) {
                current.right = new TreeNode(values[i]);
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    public static void printBFS(TreeNode root) {
        if (root == null) {
            System.out.println("[]");
            return;
        }

        List<String> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current == null) {
                result.add("null");                
            } else {
                result.add(String.valueOf(current.val));
                queue.offer(current.left);
                queue.offer(current.right);
            }
        }

        while (!result.isEmpty() && result.get(result.size() - 1).equals("null")) {
            result.remove(result.size() - 1);
        }

        System.out.println(result);
    }

    public static List<String> printDFSPreorder(TreeNode root) {
        List<String> result = new ArrayList<>();
        
        DFSPreorder(root, result);

        return result;
    }

    private static void DFSPreorder(TreeNode root, List<String> result) {
        if (root == null) {
            return;
        }
        
        result.add(String.valueOf(root.val));

        DFSPreorder(root.left, result);
        DFSPreorder(root.right, result);
    }

    // Local testing
    public static void main(String[] args) {
        TreeNode root = TreeNode.fromArray(1, 2, 3, 4, 5, 6, 7);
        // TreeNode.printBFS(root);
        System.out.println(TreeNode.printDFSPreorder(root));
        
    }
}

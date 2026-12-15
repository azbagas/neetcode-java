package trees;

import java.util.LinkedList;
import java.util.Queue;

import common.TreeNode;

public class P0226InvertBinaryTree {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            // Swap
            TreeNode temp = current.left;
            current.left = current.right;
            current.right = temp;

            if (current.left != null) {
                queue.offer(current.left);
            }

            if (current.right != null) {
               queue.offer(current.right); 
            }
        }

        return root;
    }

    public static void main(String[] args) {
        P0226InvertBinaryTree solution = new P0226InvertBinaryTree();

        TreeNode root = TreeNode.fromArray(1, 2, 3, 4, 5, 6, 7);
        TreeNode.printBFS(root);
        
        root = solution.invertTree(root);
        TreeNode.printBFS(root);
    }
}

package trees;

import common.TreeNode;

public class P0104MaximumDepthOfBinaryTree {

    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        } else {
            return Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
        }
    }

    // Local test runner
    public static void main(String[] args) {
        P0104MaximumDepthOfBinaryTree solution = new P0104MaximumDepthOfBinaryTree();
        TreeNode root = TreeNode.fromArray(3, 9, 20, null, null, 15, 7);
        int result = solution.maxDepth(root);
        System.out.println(result);
    }
}

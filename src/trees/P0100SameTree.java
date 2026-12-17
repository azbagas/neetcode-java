package trees;

// import java.util.ArrayList;
// import java.util.LinkedList;
// import java.util.List;
// import java.util.Queue;

import common.TreeNode;

public class P0100SameTree {

    // Top 1 way
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }

        if (p != null && q != null && p.val == q.val) {
            return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
        } else {
            return false;
        }
    }

    /* 
    public boolean isSameTree(TreeNode p, TreeNode q) {
        List<Integer> pList = toBFSList(p);
        List<Integer> qList = toBFSList(q);

        return pList.equals(qList);
    }

    public List<Integer> toBFSList(TreeNode root) {
        if (root == null) {
            return new ArrayList<>();
        }

        List<Integer> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current == null) {
                result.add(null);
            } else {
                result.add(current.val);
                queue.offer(current.left);
                queue.offer(current.right);
            }
        }

        return result;
    }
    */

    public static void main(String[] args) {
        P0100SameTree solution = new P0100SameTree();

        TreeNode p = TreeNode.fromArray(1, 2, 3);
        TreeNode q = TreeNode.fromArray(1, 2, 3);

        boolean result = solution.isSameTree(p, q);
        System.out.println(result);
    }
}

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    private boolean sameSubTree(TreeNode node1, TreeNode node2) {
        return  (node1 != null) && (node2 != null) &&
                ((node1.val == node2.val) ||
                ((node1.left != null) && sameSubTree(node1.left, node2)) ||
                ((node1.right != null) && sameSubTree(node1.right, node2)));
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (null == root) { return null; }

        if ((root.val == p.val) || (root.val == q.val) ||
            (sameSubTree(root.left, p) && sameSubTree(root.right, q)) ||
            (sameSubTree(root.right, p) && sameSubTree(root.left, q))) {
            return root;
        }
        
        TreeNode lca = lowestCommonAncestor(root.left, p, q);
        if (lca != null) { return lca; }

        return lowestCommonAncestor(root.right, p, q);
    }
}

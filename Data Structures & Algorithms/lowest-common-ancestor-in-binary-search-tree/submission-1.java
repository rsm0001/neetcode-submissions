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
    private boolean traverse(TreeNode node1, TreeNode node2, StringBuilder sb) {
        boolean result = false;
        if (node1 != null) {
            if (node1.val == node2.val) { sb.append("C"); return true; }
            if (traverse(node1.left, node2, sb)) { sb.append("L"); return true; }
            result = traverse(node1.right, node2, sb);
            sb.append("R");
        }
        return result;
    }

    private TreeNode findNode(TreeNode node, StringBuilder sb, int pos) {
        TreeNode result = node;
        if (pos < sb.length()) {
            if ('L' == sb.charAt(pos)) { result = findNode(node.left, sb, (pos+1)); }
            else { result = findNode(node.right, sb, (pos+1)); }
        }
        return result;
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        StringBuilder psb = new StringBuilder();
        traverse(root, p, psb);
        String pstr = psb.reverse().toString();
        StringBuilder qsb = new StringBuilder();
        traverse(root, q, qsb);
        String qstr = qsb.reverse().toString();
        StringBuilder sb = new StringBuilder();
        for (int i=0; i < pstr.length(); i++) {
            if (pstr.charAt(i) != qstr.charAt(i)) { break; }
            sb.append(pstr.charAt(i));
        }
        return findNode(root, sb, 0);
    }
}

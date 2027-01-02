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
    private void rightSideView(TreeNode node, List<Integer> reslist, int lvl) {
        if (node != null) {
            if (lvl == reslist.size()) { reslist.add(0); }
            rightSideView(node.left, reslist, (lvl+1));
            reslist.set(lvl, node.val);
            rightSideView(node.right, reslist, (lvl+1));
        }
        return;
    }

    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> reslist = new ArrayList<>();
        rightSideView(root, reslist, 0);
        return reslist;
    }
}

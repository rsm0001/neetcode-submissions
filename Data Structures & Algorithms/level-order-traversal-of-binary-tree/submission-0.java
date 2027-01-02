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
    private void levelOrder(TreeNode root, List<List<Integer>> reslist, int lvl) {
        if (root != null) {
            if (lvl == reslist.size()) { reslist.add(new ArrayList<>()); }
            levelOrder(root.left, reslist, (lvl+1));
            reslist.get(lvl).add(root.val);
            levelOrder(root.right, reslist, (lvl+1));
        }
        return;
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> reslist = new ArrayList<>();
        levelOrder(root, reslist, 0);
        return reslist;
    }
}

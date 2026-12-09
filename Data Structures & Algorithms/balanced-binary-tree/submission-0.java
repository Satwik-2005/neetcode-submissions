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

    private int check(TreeNode root) {
        if(root == null)
            return 0;

        int left = check(root.left);
        int right = check(root.right);

        if(left == -1  ||  right == -1)
            return -1;

        if(Math.abs(right - left) > 1)
            return -1;

        return Math.max(left, right) + 1;
    }

    public boolean isBalanced(TreeNode root) {
        int index = check(root);

        return (index != -1);
    }
}

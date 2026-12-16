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

    private TreeNode findMax(TreeNode root) {
        if(root.right == null)
            return root;

        return findMax(root.right);
    }

    private TreeNode deleteKey(TreeNode root) {
        if(root.left == null)
            return root.right;

        else if(root.right == null)
            return root.left;

        else {
            TreeNode rightChild = root.right;
            TreeNode peakRight = findMax(root.left);
            peakRight.right = rightChild;

            return root.left;
        }
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null)
            return null;

        if(root.val == key)
            return deleteKey(root);

        TreeNode dummmy = root;

        while(root != null) {
            if(root.val > key) {
                if(root.left != null  &&  root.left.val == key) {
                    root.left = deleteKey(root.left);
                    break;
                }

                else
                    root = root.left;
            }

            else {
                if(root.right != null  &&  root.right.val == key) {
                    root.right = deleteKey(root.right);
                    break;
                }

                else
                    root = root.right;
            }
        }

        return dummmy;
    }
}
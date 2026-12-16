class Solution {
    
    private boolean validBST(TreeNode root, long maxValue, long minValue) {
        if (root == null)    
            return true;

        if (root.val >= maxValue || root.val <= minValue)
            return false;

        // Pass (maxValue, minValue) in the exact order of the signature
        return validBST(root.left, root.val, minValue) && 
               validBST(root.right, maxValue, root.val);
    }

    public boolean isValidBST(TreeNode root) {
        return validBST(root, Long.MAX_VALUE, Long.MIN_VALUE);
    }
}

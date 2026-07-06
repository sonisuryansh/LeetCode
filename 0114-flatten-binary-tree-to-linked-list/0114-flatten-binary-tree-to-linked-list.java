class Solution {
    public void flatten(TreeNode root) {
        TreeNode curr = root;
        
        while (curr != null) {
            if (curr.left != null) {
                // Find rightmost node of left subtree
                TreeNode pred = curr.left;
                while (pred.right != null) {
                    pred = pred.right;
                }
                
                // Connect right subtree
                pred.right = curr.right;
                
                // Move left subtree to right
                curr.right = curr.left;
                curr.left = null;
            }
            curr = curr.right;
        }
    }
}

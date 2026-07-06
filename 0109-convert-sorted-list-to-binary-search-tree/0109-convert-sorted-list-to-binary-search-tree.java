class Solution {
    private ListNode head;

    public TreeNode sortedListToBST(ListNode head) {
        this.head = head;
        int size = 0;
        ListNode temp = head;
        while (temp != null) {
            size++;
            temp = temp.next;
        }
        return buildBST(size);
    }

    private TreeNode buildBST(int n) {
        if (n <= 0) return null;

        // Build left subtree
        TreeNode left = buildBST(n / 2);

        // Root node
        TreeNode root = new TreeNode(head.val);
        root.left = left;

        // Move to next list node
        head = head.next;

        // Build right subtree
        root.right = buildBST(n - n / 2 - 1);
        return root;
    }
}

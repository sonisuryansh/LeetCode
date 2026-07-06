class Solution {
    public Node connect(Node root) {
        Node curr = root;
        
        while (curr != null) {
            Node nextLevelHead = null; // first node of the next level
            Node nextLevelPrev = null; // previous node in the next level
            
            while (curr != null) {
                if (curr.left != null) {
                    if (nextLevelPrev != null) {
                        nextLevelPrev.next = curr.left;
                    } else {
                        nextLevelHead = curr.left;
                    }
                    nextLevelPrev = curr.left;
                }
                
                if (curr.right != null) {
                    if (nextLevelPrev != null) {
                        nextLevelPrev.next = curr.right;
                    } else {
                        nextLevelHead = curr.right;
                    }
                    nextLevelPrev = curr.right;
                }
                
                curr = curr.next;
            }
            
            curr = nextLevelHead; // move to next level
        }
        
        return root;
    }
}

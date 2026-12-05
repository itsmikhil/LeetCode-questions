
class Solution {

    class NodeInfo {
        boolean isBST;
        int min;
        int max;
        int size;

        NodeInfo(boolean isBST, int min, int max, int size) {
            this.isBST = isBST;
            this.min = min;
            this.max = max;
            this.size = size;
        }
    }

    NodeInfo solve(Node root) {

        // CASE 1: Empty subtree is always a valid BST
        // Use extreme values so comparisons work automatically:
        // left.max = MIN_VALUE and right.min = MAX_VALUE
        if(root == null) {
            return new NodeInfo(true, Integer.MAX_VALUE,
                                Integer.MIN_VALUE, 0);
        }

        // POSTORDER: Left -> Right -> Root
        // Why? To check whether root forms a BST, we need:
        // 1. Whether left and right subtrees are BSTs
        // 2. Maximum value in left subtree
        // 3. Minimum value in right subtree
        // So we must process both children before the root.

        NodeInfo left = solve(root.left);
        NodeInfo right = solve(root.right);

        // CASE 2: Current subtree is a valid BST
        // Both children must be BSTs
        // Root must be greater than maximum of left subtree
        // Root must be smaller than minimum of right subtree
        if(left.isBST && right.isBST &&
           root.data > left.max && root.data < right.min) {

            // Entire subtree is a BST, so combine both sizes + root
            int size = left.size + right.size + 1;

            // Pass updated min and max information to parent
            int min = Math.min(root.data, left.min);
            int max = Math.max(root.data, right.max);

            return new NodeInfo(true, min, max, size);
        }

        // CASE 3: Current subtree is NOT a BST
        // But a valid BST might exist in its left or right subtree
        // Preserve the maximum BST size found in either child
        // isBST = false ensures parent cannot consider this subtree a BST
        return new NodeInfo(false, Integer.MIN_VALUE,
                            Integer.MAX_VALUE,
                            Math.max(left.size, right.size));
    }

    static int largestBst(Node root) {
        Solution obj = new Solution();

        // Final size contains the largest BST found in the tree
        return obj.solve(root).size;
    }
}

import java.util.ArrayDeque;
import java.util.Deque;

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
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        Deque<TreeNode> stack = new ArrayDeque<>();

        for (int num : nums) {
            TreeNode curr = new TreeNode(num);

            // Pop smaller nodes; the last popped becomes the left child of curr
            while (!stack.isEmpty() && stack.peek().val < num) {
                curr.left = stack.pop();
            }

            // If stack is not empty, curr is the right child of the nearest greater node
            if (!stack.isEmpty()) {
                stack.peek().right = curr;
            }

            stack.push(curr);
        }

        // The bottom-most element in the stack is the overall maximum (root)
        return stack.isEmpty() ? null : stack.peekLast();
    }
}

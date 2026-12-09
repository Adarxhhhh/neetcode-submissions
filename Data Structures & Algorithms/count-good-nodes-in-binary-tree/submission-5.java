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
    public int goodNodes(TreeNode root) {
        if(root == null) return 0;
        return findGoodNodes(root, Integer.MIN_VALUE);
    }

    public int findGoodNodes(TreeNode node, int maxVal){
        if(node == null) return 0;

        int curr = 0;
        if(node.val >= maxVal) curr++;
        maxVal = Math.max(node.val, maxVal);

        int left = findGoodNodes(node.left, maxVal);
        int right = findGoodNodes(node.right, maxVal);

        return curr + left + right;
    }
}

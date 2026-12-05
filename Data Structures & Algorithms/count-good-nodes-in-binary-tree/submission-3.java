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

        int currVal = 0;
        if(node.val >= maxVal){
            currVal++;
        }
        maxVal = Math.max(maxVal, node.val);
        return currVal + findGoodNodes(node.left, maxVal) + findGoodNodes(node.right, maxVal);
    }
}

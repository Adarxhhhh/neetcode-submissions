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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null) return new TreeNode(val);

        insertNode(root, new TreeNode(-1), val);
        return root;
    }

    public void insertNode(TreeNode node, TreeNode parent, int val){
        if(node == null){
            TreeNode newNode = new TreeNode(val);
            if(parent.val > val){
                parent.left = newNode;
            }else{
                parent.right = newNode;
            }
        return;
        }

        if(val < node.val){
            insertNode(node.left, node, val);
        }else{
            insertNode(node.right, node, val);
        }
    }
}
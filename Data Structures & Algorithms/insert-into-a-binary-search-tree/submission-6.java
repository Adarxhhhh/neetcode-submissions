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
        insert(root, new TreeNode(-1), val);
        return root;
    }

    public void insert(TreeNode node, TreeNode parent,int val){
        if(node == null){
            TreeNode newNode = new TreeNode(val);
            if(val < parent.val){
                parent.left = newNode;
            }else{
                parent.right = newNode;
            }
        return;
        }

        if(val < node.val) insert(node.left, node, val);
        else insert(node.right, node, val);
    }
}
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
    public TreeNode removeLeafNodes(TreeNode root, int target) {
        if(root == null) return null;
        removeTargetLeaves(root, new TreeNode(-1), target, 0);

        if(isLeaf(root) && root.val == target) return null;

    return root;
    }

    public void removeTargetLeaves(TreeNode node, TreeNode parent, int target, int side){
        if(node == null) return;

        removeTargetLeaves(node.left, node, target, 0);
        removeTargetLeaves(node.right, node, target, 1);

        if(isLeaf(node) && node.val == target){
            if(side == 0){
                parent.left = null;
            }else if(side == 1){
                parent.right = null;
            }
        }
    }

    public boolean isLeaf(TreeNode node){
        if(node.left == null && node.right == null){
            return true;
        }else{
            return false;
        }
    }
}
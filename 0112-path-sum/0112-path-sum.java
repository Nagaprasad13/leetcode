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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return traverse(root,targetSum);
    }
    public boolean traverse(TreeNode curr,int target){
        if(curr==null){
            return false;
        }
        if(curr.val==target&&curr.right==null&&curr.left==null){
            return true;
        }
        boolean left=traverse(curr.left,target-curr.val);
        boolean right=traverse(curr.right,target-curr.val);
        return left||right;
    }
}
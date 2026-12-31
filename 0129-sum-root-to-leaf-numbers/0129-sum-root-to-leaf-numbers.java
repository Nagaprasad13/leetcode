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
    public int sumNumbers(TreeNode root) {
        return traverse(root,0);
    }
    public int traverse(TreeNode curr,int ans){
        if(curr==null){
            return 0;
        }
        if(curr.left==null&&curr.right==null){
            return ans*10+curr.val;
        }
        return traverse(curr.left,ans*10+curr.val)+traverse(curr.right,ans*10+curr.val);
    }
}
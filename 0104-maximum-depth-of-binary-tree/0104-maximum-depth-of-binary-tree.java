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
    int maxDepth=0;
    public int maxDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        traverse(root,1);//traversing level by level
        return maxDepth;//top down approach
    }
    public void traverse(TreeNode curr,int depth){
    
        maxDepth=Math.max(maxDepth,depth);
        if(curr.left!=null){
            traverse(curr.left,depth+1);
        }
        if(curr.right!=null){
            traverse(curr.right,depth+1);
        }
    }
}
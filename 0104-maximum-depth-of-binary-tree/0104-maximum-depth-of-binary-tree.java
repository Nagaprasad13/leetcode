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
    public int maxDepth(TreeNode root) {
        int depth=traverse(root);
        return depth-1;
    }
    public static int traverse(TreeNode curr){
        if(curr==null){
            return 1;
        }
        return Math.max(traverse(curr.left),traverse(curr.right))+1;
    }
}
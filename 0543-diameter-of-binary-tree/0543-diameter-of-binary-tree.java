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
    int max=0;
    public int diameterOfBinaryTree(TreeNode root) {
        diameter(root);
        return max;
    }
    public int  diameter(TreeNode curr){
        if(curr==null){
            return 0;
        }
        int left=diameter(curr.left);
        int right=diameter(curr.right);
        int curDiameter=left+right;
        max=Math.max(max,curDiameter);
        return 1+Math.max(left,right);
    }
}
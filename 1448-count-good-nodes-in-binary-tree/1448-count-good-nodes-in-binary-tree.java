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
    int count=0;
    public int goodNodes(TreeNode root) {
        if(root==null){
            return 0;
        }
        traverse(root,root.val);
        return count;
    }
    public void traverse(TreeNode curr,int maxVal){
        if(curr==null){
            return;
        }
        if(maxVal<=curr.val){
            maxVal=curr.val;
            count++;
        }//try to find the maxval for every path and count it 
        traverse(curr.left,maxVal);
        traverse(curr.right,maxVal);
    }
    
}
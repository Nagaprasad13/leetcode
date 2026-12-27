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
    boolean ans=false;
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root==null){
            return false;
        }
        int sum=0;
        traverse(root,sum,targetSum); 
        return ans;   
    }
    public void traverse(TreeNode curr,int sum,int target){
        sum+=curr.val;
        //System.out.println(sum);
        if(curr.left==null&&curr.right==null){
            if(sum==target){
                ans=ans||true;
            }
        }
        if(curr.left!=null){
            traverse(curr.left,sum,target);
        }
        if(curr.right!=null){
            traverse(curr.right,sum,target);
        }
    }
}
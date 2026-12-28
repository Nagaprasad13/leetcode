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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        return traverse(p,q);
    }
    public boolean traverse(TreeNode c1,TreeNode c2){
        if(c1==null&&c2==null){
            return true;
        }
        if(c1==null||c2==null){
            return false;
        }
        if(c1.val!=c2.val){
            return false;
        }
        return traverse(c1.left,c2.left)&&traverse(c1.right,c2.right);
    }
}